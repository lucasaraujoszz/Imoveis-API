-- 1. Criar tabela de perfis e tabela associativa (N:N)
CREATE TABLE perfis (
    id SMALLSERIAL PRIMARY KEY,
    nome VARCHAR(30) UNIQUE NOT NULL,
    descricao VARCHAR(150)
);

CREATE TABLE usuario_perfis (
    usuario_id BIGINT NOT NULL,
    perfil_id SMALLINT NOT NULL,
    atribuido_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (usuario_id, perfil_id),
    CONSTRAINT fk_usuario_perfis_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios (id),
    CONSTRAINT fk_usuario_perfis_perfil FOREIGN KEY (perfil_id) REFERENCES perfis (id)
);

-- 2. Popular os perfis fixos do sistema (Seed)
INSERT INTO perfis (nome, descricao) VALUES
    ('VENDEDOR', 'Perfil responsável por anunciar e gerenciar imóveis'),
    ('COMPRADOR', 'Perfil responsável por comprar e financiar imóveis');

-- 3. Migrar os perfis existentes (se houver usuários) antes de apagar a coluna antiga
INSERT INTO usuario_perfis (usuario_id, perfil_id, atribuido_em)
SELECT u.id, p.id, CURRENT_TIMESTAMP
FROM usuarios u
JOIN perfis p ON p.nome = u.perfil;

-- 4. Remover a coluna antiga 'perfil' da tabela usuarios
ALTER TABLE usuarios DROP COLUMN perfil;

-- 5. Limpar máscaras de CPF e CEP antes de reduzir o tamanho das colunas
UPDATE usuarios
SET cpf = REGEXP_REPLACE(cpf, '[^0-9]', '', 'g')
WHERE cpf ~ '[^0-9]';

UPDATE enderecos
SET cep = REGEXP_REPLACE(cep, '[^0-9]', '', 'g')
WHERE cep ~ '[^0-9]';

-- 6. Alterar CPF e CEP para tamanho fixo sem máscara
ALTER TABLE usuarios ALTER COLUMN cpf TYPE CHAR(11);
ALTER TABLE enderecos ALTER COLUMN cep TYPE CHAR(8);

-- 7. Adicionar CHECK constraints para garantir integridade dos domínios fixos
ALTER TABLE imoveis
    ADD CONSTRAINT chk_imoveis_status CHECK (status IN ('DISPONIVEL', 'VENDIDO', 'INATIVO'));

ALTER TABLE financiamentos
    ADD CONSTRAINT chk_financiamentos_sistema CHECK (sistema_amortizacao IN ('SAC', 'PRICE')),
    ADD CONSTRAINT chk_financiamentos_status CHECK (status IN ('ATIVO', 'QUITADO'));

ALTER TABLE parcelas
    ADD CONSTRAINT chk_parcelas_status CHECK (status IN ('PENDENTE', 'PAGA', 'CANCELADA'));

ALTER TABLE amortizacoes_extraordinarias
    ADD CONSTRAINT chk_amortizacoes_estrategia CHECK (estrategia IN ('REDUZIR_PRAZO', 'REDUZIR_PARCELA'));

-- 8. Permitir revendas futuras (remover UNIQUE antigo) e garantir apenas 1 financiamento ATIVO por imóvel
ALTER TABLE financiamentos DROP CONSTRAINT IF EXISTS financiamentos_imovel_id_key;

CREATE UNIQUE INDEX uq_financiamento_ativo_por_imovel
    ON financiamentos (imovel_id)
    WHERE status = 'ATIVO';
-- 1. Atualizar a CHECK constraint de status para aceitar REFINANCIADO
ALTER TABLE financiamentos
    DROP CONSTRAINT chk_financiamentos_status;

ALTER TABLE financiamentos
    ADD CONSTRAINT chk_financiamentos_status
    CHECK (status IN ('ATIVO', 'QUITADO', 'REFINANCIADO'));

-- 2. Adicionar auto-relacionamento para rastrear o contrato original
ALTER TABLE financiamentos
    ADD COLUMN financiamento_origem_id BIGINT NULL,
    ADD CONSTRAINT fk_financiamento_origem
        FOREIGN KEY (financiamento_origem_id) REFERENCES financiamentos (id);
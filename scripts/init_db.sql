-- Garante que estamos usando o schema público
SET search_path TO public;

-- ======================================
-- CRIAÇÃO DAS TABELAS
-- ======================================

-- Tabela de Usuários (Funcionários e Técnicos)
CREATE TABLE IF NOT EXISTS usuarios (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    perfil VARCHAR(20) NOT NULL CHECK (perfil IN ('FUNCIONARIO', 'TECNICO', 'ADMIN'))
);

-- Tabela de Chamados (Tickets)
CREATE TABLE IF NOT EXISTS chamados (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    descricao TEXT,
    data_abertura TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    data_fechamento TIMESTAMP WITH TIME ZONE,
    
    -- (ABERTO, EM_ANDAMENTO, FECHADO)
    status VARCHAR(20) NOT NULL DEFAULT 'ABERTO',
    
    -- (BAIXA, MEDIA, ALTA)
    prioridade VARCHAR(20) NOT NULL DEFAULT 'BAIXA',
    
    -- Chaves Estrangeiras (Relacionamentos)
    -- Quem abriu o chamado (Funcionário)
    solicitante_id INTEGER NOT NULL,
    
    -- Quem está atendendo (Técnico)
    tecnico_id INTEGER,
    
    CONSTRAINT fk_solicitante FOREIGN KEY (solicitante_id) REFERENCES usuarios(id),
    CONSTRAINT fk_tecnico FOREIGN KEY (tecnico_id) REFERENCES usuarios(id)
);

-- ======================================
-- INSERTS INICIAIS (Dados de Simulação)
-- ======================================
-- (Senhas simuladas como '1234' em bcrypt - apenas para exemplo)
-- $2a$10$fP2pEw9.HK.2kSgEDQY.Ueyy39G1y.p8w.26.Kj.SgJ.Y8.3Q.5iG

INSERT INTO usuarios (nome, email, senha, perfil)
VALUES 
('Admin do Sistema', 'admin@email.com', '$2a$10$fP2pEw9.HK.2kSgEDQY.Ueyy39G1y.p8w.26.Kj.SgJ.Y8.3Q.5iG', 'ADMIN'),
('Ana (Funcionária)', 'ana@email.com', '$2a$10$fP2pEw9.HK.2kSgEDQY.Ueyy39G1y.p8w.26.Kj.SgJ.Y8.3Q.5iG', 'FUNCIONARIO'),
('Bruno (Técnico)', 'bruno@email.com', '$2a$10$fP2pEw9.HK.2kSgEDQY.Ueyy39G1y.p8w.26.Kj.SgJ.Y8.3Q.5iG', 'TECNICO');

INSERT INTO chamados (titulo, descricao, solicitante_id, tecnico_id, status, prioridade)
VALUES
('Impressora não funciona', 'A impressora do 3º andar não está imprimindo.', 2, 3, 'EM_ANDAMENTO', 'MEDIA'),
('Mouse quebrado', 'Meu mouse parou de funcionar.', 2, NULL, 'ABERTO', 'BAIXA');
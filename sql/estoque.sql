-- ============================================================
-- SUPERMERCADO SMART - Script de criação do banco de dados
-- ============================================================

CREATE DATABASE supermercado;

\c supermercado;

-- ============================================================
-- TABELA: FORNECEDOR
-- ============================================================
CREATE TABLE Fornecedor (
    cnpj CHAR(14) PRIMARY KEY,
    razao_social VARCHAR(150) NOT NULL,
    email VARCHAR(100),
    telefone VARCHAR(20) NOT NULL
);

ALTER TABLE Fornecedor
ADD CONSTRAINT uk_fornecedor_email UNIQUE(email);

-- ============================================================
-- TABELA: CATEGORIA
-- ============================================================
CREATE TABLE Categoria (
    id_categoria SERIAL PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    descricao VARCHAR(255)
);

ALTER TABLE Categoria
ADD CONSTRAINT uk_categoria_nome UNIQUE(nome);

-- ============================================================
-- TABELA: PRATELEIRA
-- ============================================================
CREATE TABLE Prateleira (
    id_prateleira SERIAL PRIMARY KEY,
    corredor VARCHAR(10) NOT NULL,
    nivel VARCHAR(20) NOT NULL,
    capacidade_maxima INTEGER NOT NULL,
    CONSTRAINT ck_capacidade
        CHECK(capacidade_maxima > 0)
);

-- ============================================================
-- TABELA: FUNCIONARIO
-- ============================================================
CREATE TABLE Funcionario (
    cpf CHAR(11) PRIMARY KEY,
    nome_primeiro VARCHAR(50) NOT NULL,
    nome_sobrenome VARCHAR(100) NOT NULL,
    data_admissao DATE NOT NULL,
    cargo VARCHAR(60) NOT NULL
);

-- ============================================================
-- TABELA: PRODUTO
-- ============================================================
CREATE TABLE Produto (
    id_produto SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    preco_unitario DECIMAL(10,2) NOT NULL,
    data_validade DATE,
    dimensao_altura DECIMAL(6,2),
    dimensao_largura DECIMAL(6,2),
    dimensao_profundidade DECIMAL(6,2),
    qtd_estoque INTEGER NOT NULL DEFAULT 0,
    id_categoria INTEGER NOT NULL,
    fornecedor_cnpj CHAR(14) NOT NULL,

    CONSTRAINT fk_produto_categoria
        FOREIGN KEY(id_categoria)
        REFERENCES Categoria(id_categoria),

    CONSTRAINT fk_produto_fornecedor
        FOREIGN KEY(fornecedor_cnpj)
        REFERENCES Fornecedor(cnpj),

    CONSTRAINT ck_preco
        CHECK(preco_unitario > 0),

    CONSTRAINT ck_qtd
        CHECK(qtd_estoque >= 0)
);

-- ============================================================
-- TABELA: LOTE
-- ============================================================
CREATE TABLE Lote (
    id_lote SERIAL PRIMARY KEY,
    quantidade_entrada INTEGER NOT NULL,
    data_fabricacao DATE NOT NULL,
    data_validade DATE NOT NULL,
    custo_aquisicao DECIMAL(10,2) NOT NULL,

    id_produto INTEGER NOT NULL,
    funcionario_cpf CHAR(11) NOT NULL,

    CONSTRAINT fk_lote_produto
        FOREIGN KEY(id_produto)
        REFERENCES Produto(id_produto)
        ON DELETE CASCADE,

    CONSTRAINT fk_lote_funcionario
        FOREIGN KEY(funcionario_cpf)
        REFERENCES Funcionario(cpf),

    CONSTRAINT ck_qtd_entrada
        CHECK(quantidade_entrada > 0),

    CONSTRAINT ck_custo
        CHECK(custo_aquisicao > 0)
);

-- ============================================================
-- TABELA: VENDA
-- ============================================================
CREATE TABLE Venda (

    id_venda SERIAL PRIMARY KEY,

    data_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    valor_total DECIMAL(10,2) NOT NULL,

    forma_pagamento VARCHAR(30) NOT NULL,

    funcionario_cpf CHAR(11) NOT NULL,

    CONSTRAINT fk_venda_funcionario
        FOREIGN KEY(funcionario_cpf)
        REFERENCES Funcionario(cpf),

    CONSTRAINT ck_valor
        CHECK(valor_total > 0),

    CONSTRAINT ck_pagamento
        CHECK(
            forma_pagamento IN
            ('DINHEIRO',
             'PIX',
             'CARTAO_CREDITO',
             'CARTAO_DEBITO')
        )
);

-- ============================================================
-- TABELA: ITEM_VENDA
-- ============================================================
CREATE TABLE Item_Venda (

    id_item SERIAL PRIMARY KEY,

    id_venda INTEGER NOT NULL,

    id_produto INTEGER NOT NULL,

    quantidade INTEGER NOT NULL,

    preco_unitario DECIMAL(10,2) NOT NULL,

    subtotal DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_item_venda
        FOREIGN KEY(id_venda)
        REFERENCES Venda(id_venda)
        ON DELETE CASCADE,

    CONSTRAINT fk_item_produto
        FOREIGN KEY(id_produto)
        REFERENCES Produto(id_produto),

    CONSTRAINT ck_quantidade
        CHECK(quantidade > 0),

    CONSTRAINT ck_subtotal
        CHECK(subtotal > 0)
);

-- ============================================================
-- TABELA: MOVIMENTACAO_ESTOQUE
-- ============================================================
CREATE TABLE Movimentacao_Estoque (

    id_movimentacao SERIAL PRIMARY KEY,

    tipo_movimentacao VARCHAR(20) NOT NULL,

    quantidade INTEGER NOT NULL,

    data_movimentacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    observacao VARCHAR(255),

    id_produto INTEGER NOT NULL,

    funcionario_cpf CHAR(11) NOT NULL,

    CONSTRAINT fk_mov_produto
        FOREIGN KEY(id_produto)
        REFERENCES Produto(id_produto),

    CONSTRAINT fk_mov_funcionario
        FOREIGN KEY(funcionario_cpf)
        REFERENCES Funcionario(cpf),

    CONSTRAINT ck_tipo
        CHECK(
            tipo_movimentacao IN
            ('ENTRADA',
             'SAIDA',
             'PERDA',
             'AJUSTE')
        ),

    CONSTRAINT ck_mov_qtd
        CHECK(quantidade > 0)
);

-- ============================================================
-- ÍNDICES
-- ============================================================

CREATE INDEX idx_produto_nome
ON Produto(nome);

CREATE INDEX idx_produto_categoria
ON Produto(id_categoria);

CREATE INDEX idx_produto_fornecedor
ON Produto(fornecedor_cnpj);

CREATE INDEX idx_lote_produto
ON Lote(id_produto);

CREATE INDEX idx_venda_data
ON Venda(data_hora);

CREATE INDEX idx_item_venda
ON Item_Venda(id_venda);

CREATE INDEX idx_movimentacao
ON Movimentacao_Estoque(data_movimentacao);

-- ============================================================
-- INSERTS - CATEGORIAS
-- ============================================================

INSERT INTO Categoria(nome, descricao)
VALUES
('Bebidas','Refrigerantes e sucos'),
('Laticínios','Leite e derivados'),
('Hortifruti','Frutas e verduras'),
('Limpeza','Produtos de limpeza'),
('Mercearia','Produtos secos');

-- ============================================================
-- INSERTS - FORNECEDORES
-- ============================================================

INSERT INTO Fornecedor
VALUES
('11111111111111','Ambev','contato@ambev.com','86999990001'),
('22222222222222','Nestlé','contato@nestle.com','86999990002'),
('33333333333333','Ypê','contato@ype.com','86999990003');

-- ============================================================
-- INSERTS - FUNCIONÁRIOS
-- ============================================================

INSERT INTO Funcionario
VALUES
('11111111111','Maria','Silva','2024-01-15','Estoquista'),
('22222222222','João','Oliveira','2024-03-20','Caixa'),
('33333333333','Carlos','Souza','2024-04-10','Gerente');

-- ============================================================
-- INSERTS - PRATELEIRAS
-- ============================================================

INSERT INTO Prateleira(corredor,nivel,capacidade_maxima)
VALUES
('A1','Superior',200),
('A1','Inferior',250),
('B2','Centro',300);

-- ============================================================
-- INSERTS - PRODUTOS
-- ============================================================

INSERT INTO Produto
(nome,descricao,preco_unitario,data_validade,
dimensao_altura,dimensao_largura,dimensao_profundidade,
qtd_estoque,id_categoria,fornecedor_cnpj)

VALUES

('Coca-Cola 2L','Refrigerante',12.50,'2026-12-31',
35,12,12,
120,1,'11111111111111'),

('Leite Integral','Caixa 1L',5.90,'2026-05-10',
20,7,7,
200,2,'22222222222222'),

('Detergente','500ml',2.99,NULL,
18,5,5,
90,4,'33333333333333');

-- ============================================================
-- INSERTS - LOTES
-- ============================================================

INSERT INTO Lote
(quantidade_entrada,data_fabricacao,data_validade,
custo_aquisicao,id_produto,funcionario_cpf)

VALUES

(100,'2025-05-10','2026-12-31',9.50,1,'11111111111'),

(200,'2025-04-15','2026-05-10',4.50,2,'11111111111'),

(90,'2025-06-01','2030-01-01',2.10,3,'11111111111');
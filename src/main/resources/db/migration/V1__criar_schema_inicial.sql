CREATE TABLE IF NOT EXISTS usuario (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    senha VARCHAR(100) NOT NULL,
    perfil VARCHAR(20) NOT NULL,
    apelido VARCHAR(50),
    foto_url VARCHAR(255),
    CONSTRAINT usuario_email_key UNIQUE (email)
);

CREATE TABLE IF NOT EXISTS categoria (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    CONSTRAINT categoria_nome_key UNIQUE (nome)
);

CREATE TABLE IF NOT EXISTS jogo (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT,
    preco NUMERIC(10, 2) NOT NULL,
    categoria_id INT NOT NULL,
    url_imagem VARCHAR(255),
    desenvolvedora VARCHAR(100),
    requisitos_minimos TEXT,
    requisitos_recomendados TEXT,
    CONSTRAINT fk_categoria
        FOREIGN KEY (categoria_id)
        REFERENCES categoria(id)
        ON DELETE RESTRICT
);

CREATE TABLE IF NOT EXISTS biblioteca (
    id SERIAL PRIMARY KEY,
    usuario_id INT NOT NULL,
    jogo_id INT NOT NULL,
    data_compra TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_usuario_jogo UNIQUE (usuario_id, jogo_id),
    CONSTRAINT fk_biblioteca_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuario(id),
    CONSTRAINT fk_biblioteca_jogo
        FOREIGN KEY (jogo_id)
        REFERENCES jogo(id)
);

-- V2: dados iniciais (admin, categorias e jogos de exemplo)
-- Senha do admin em BCrypt (gerada fora do banco); nunca guardar senha em texto puro.

INSERT INTO usuario (nome, email, senha, perfil, apelido, foto_url)
VALUES ('Admin Master', 'admin@jpgames.com', '$2a$10$xMt17s09es6aDIYY9jQ0cum7VO61mwzDYbiCj./6pqKYY8x1bjxqS', 'admin', 'Admin Master', 'img/avatar1.png');

INSERT INTO categoria (nome)
VALUES ('Ação'), ('Terror'), ('RPG'), ('Aventura'), ('Estratégia');

INSERT INTO jogo (titulo, descricao, preco, categoria_id, url_imagem, desenvolvedora,
                  requisitos_minimos, requisitos_recomendados)
VALUES
    ('Helldivers 2',
     'Jogo de tiro cooperativo focado em espalhar a democracia gerenciada.',
     199.90,
     (SELECT id FROM categoria WHERE nome = 'Ação'),
     'img/helldivers2.png',
     'Arrowhead Game Studios',
     'SO: Windows 10 64 bits
Processador: Intel Core i7-4790K ou AMD Ryzen 5 1500X
Memória: 8 GB RAM
Placa de vídeo: NVIDIA GeForce GTX 1050 Ti ou AMD Radeon RX 470
Armazenamento: 135 GB disponíveis',
     'SO: Windows 10 64 bits
Processador: Intel Core i7-9700K ou AMD Ryzen 7 3700X
Memória: 16 GB RAM
Placa de vídeo: NVIDIA GeForce RTX 2060 ou AMD Radeon RX 6600XT
Armazenamento: 135 GB disponíveis'),
    ('Outlast',
     'Jogo de terror em primeira pessoa focado em investigação e sobrevivência.',
     53.00,
     (SELECT id FROM categoria WHERE nome = 'Terror'),
     'img/outlast.png',
     'Red Barrels',
     'SO: Windows 7
Processador: Intel Core 2 Duo
Memória: 2 GB RAM
Placa de vídeo: 512 MB
Armazenamento: 5 GB disponíveis',
     'SO: Windows 10
Processador: Intel Core i5
Memória: 4 GB RAM
Placa de vídeo: 1 GB
Armazenamento: 5 GB disponíveis'),
    ('Baldurs Gate 3',
     'RPG de fantasia com escolhas, exploração e combate estratégico.',
     134.00,
     (SELECT id FROM categoria WHERE nome = 'RPG'),
     'img/baldurs.png',
     'Larian Studios',
     'SO: Windows 10 64 bits
Processador: Intel i5-4690 ou AMD FX 8350
Memória: 8 GB RAM
Placa de vídeo: GTX 970 ou RX 480
Armazenamento: 150 GB disponíveis',
     'SO: Windows 10 64 bits
Processador: Intel i7-8700K ou AMD Ryzen 5 3600
Memória: 16 GB RAM
Placa de vídeo: RTX 2060 Super ou RX 5700 XT
Armazenamento: 150 GB disponíveis');
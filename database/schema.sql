CREATE TABLE usuario (
  id SERIAL PRIMARY KEY, nome VARCHAR(100) NOT NULL, email VARCHAR(150) NOT NULL UNIQUE,
  senha VARCHAR(64) NOT NULL, ativo BOOLEAN NOT NULL DEFAULT TRUE);
CREATE TABLE produto (
  id SERIAL PRIMARY KEY, nome VARCHAR(100) NOT NULL, descricao VARCHAR(255),
  preco NUMERIC(10,2) NOT NULL, ativo BOOLEAN NOT NULL DEFAULT TRUE);
CREATE TABLE pedido (
  id SERIAL PRIMARY KEY, usuario_id INT NOT NULL REFERENCES usuario(id),
  data_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, total NUMERIC(12,2) NOT NULL);
CREATE TABLE pedido_item (
  id SERIAL PRIMARY KEY, pedido_id INT NOT NULL REFERENCES pedido(id),
  produto_id INT NOT NULL REFERENCES produto(id), quantidade INT NOT NULL CHECK (quantidade > 0),
  preco_unitario NUMERIC(10,2) NOT NULL);

INSERT INTO usuario (nome, email, senha) VALUES
 ('Carlos Lima', 'carlos@email.com', encode(sha256('123456'), 'hex'));
INSERT INTO produto (nome, descricao, preco) VALUES
 ('Mouse', 'Mouse óptico USB', 80.00),
 ('Teclado', 'Teclado ABNT2', 120.00),
 ('Monitor', 'Monitor de 24 polegadas', 899.90);

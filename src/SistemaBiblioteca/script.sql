CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

CREATE TABLE IF NOT EXISTS livros (
                                      id INT AUTO_INCREMENT PRIMARY KEY,
                                      titulo VARCHAR(100) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    isbn VARCHAR(20),
    ano INT,
    quantidade INT DEFAULT 0
    );

CREATE TABLE IF NOT EXISTS clientes (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        nome VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    telefone VARCHAR(20)
    );

CREATE TABLE IF NOT EXISTS emprestimos (
                                           id INT AUTO_INCREMENT PRIMARY KEY,
                                           livro_id INT NOT NULL,
                                           cliente_id INT NOT NULL,
                                           data_emprestimo DATE NOT NULL,
                                           data_devolucao DATE,
                                           status VARCHAR(20) DEFAULT 'ATIVO',
    FOREIGN KEY (livro_id) REFERENCES livros(id),
    FOREIGN KEY (cliente_id) REFERENCES clientes(id)
    );
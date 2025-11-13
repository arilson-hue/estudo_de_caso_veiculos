CREATE TABLE veiculos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    marca VARCHAR(100) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    ano INT NOT NULL,
    cor VARCHAR(50),
    preco DECIMAL(10,2) NOT NULL,
    quilometragem INT,
    status VARCHAR(50),
    placa VARCHAR(10) UNIQUE NOT NULL
);

INSERT INTO veiculos (marca, modelo, ano, cor, preco, quilometragem, status, placa)
VALUES 
('Toyota', 'Corolla', 2020, 'Prata', 95000.00, 45000, 'Disponível', 'AAA1111'),
('Honda', 'Civic', 2019, 'Preto', 87000.00, 52000, 'Vendido', 'BBB2222'),
('Chevrolet', 'Onix', 2022, 'Branco', 78000.00, 12000, 'Disponível', 'CCC3333'),
('Volkswagen', 'Gol', 2018, 'Vermelho', 55000.00, 68000, 'Disponível', 'DDD4444');
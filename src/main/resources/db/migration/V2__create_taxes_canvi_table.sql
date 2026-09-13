CREATE TABLE taxes_canvi (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    divisa VARCHAR(50) NOT NULL,
    taxa_canvi DECIMAL(10, 6) NOT NULL,
    data_actualitzacio DATETIME NOT NULL
);

CREATE INDEX idx_divisa_data ON taxes_canvi(divisa, data_actualitzacio DESC)
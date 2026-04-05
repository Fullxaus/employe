-- Standalone DDL: зарплата DECIMAL(12,0) — целые единицы валюты (scale 0).
CREATE TABLE IF NOT EXISTS employe (
    id UUID NOT NULL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    salary DECIMAL(12, 0) NOT NULL
);

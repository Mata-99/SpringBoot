IF OBJECT_ID('Hardware', 'U') IS NOT NULL
DROP TABLE Hardware;

CREATE TABLE Hardware (
                          id INT IDENTITY(1,1) PRIMARY KEY,
                          naziv VARCHAR(100),
                          sifra VARCHAR(50),
                          cijena DECIMAL(10,2),
                          tip VARCHAR(50),
                          kolicinaNaStanju INT
);
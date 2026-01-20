INSERT INTO pessoas (id, nome, idade) VALUES (1, 'João Silva', 30);
INSERT INTO pessoas (id, nome, idade) VALUES (2, 'Maria Oliveira', 25);
INSERT INTO pessoas (id, nome, idade) VALUES (3, 'Carlos Souza', 40);
INSERT INTO pessoas (id, nome, idade) VALUES (4, 'Ana Pereira', 22);
INSERT INTO pessoas (id, nome, idade) VALUES (5, 'Pedro Lima', 35);
INSERT INTO pessoas (id, nome, idade) VALUES (6, 'Juliana Costa', 28);
INSERT INTO pessoas (id, nome, idade) VALUES (7, 'Rafael Gomes', 33);

ALTER SEQUENCE IF EXISTS pessoa_seq RESTART WITH 8;
-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;

INSERT INTO productos(nombre, descripcion, precio, stock) VALUES ('Laptop', 'Laptop de 14 pulgadas', 2500.00, 10);
INSERT INTO productos(nombre, descripcion, precio, stock) VALUES ('Mouse', 'Mouse inalámbrico', 45.50, 50);
INSERT INTO productos(nombre, descripcion, precio, stock) VALUES ('Teclado', 'Teclado mecánico', 120.00, 25);
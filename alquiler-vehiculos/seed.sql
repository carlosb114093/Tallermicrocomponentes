-- Datos de prueba para vehiculos_db
-- Pegar y ejecutar en phpMyAdmin con la base vehiculos_db seleccionada,
-- DESPUES de haber arrancado el microservicio vehiculos al menos una vez
-- (para que Hibernate haya creado la tabla).

USE vehiculos_db;

INSERT INTO vehiculos (marca, modelo, matricula, tipo, precio_dia, disponible) VALUES
  ('Seat',    'Ibiza',   '1234ABC', 'TURISMO',   35.00, 1),
  ('Renault', 'Clio',    '5678DEF', 'TURISMO',   32.00, 1),
  ('Toyota',  'RAV4',    '9012GHI', 'SUV',       55.00, 1),
  ('Ford',    'Transit', '3456JKL', 'FURGONETA', 75.00, 1),
  ('Honda',   'CB500',   '7890MNO', 'MOTO',      28.00, 1);

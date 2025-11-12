USE recursos_humanos;
GO

INSERT INTO TipoDocumento (nombre) VALUES  
('Cédula de ciudadanía'), 
('Cédula de extranjería'), 
('Pasaporte');

INSERT INTO EstadoCivil (nombre) VALUES 
('Soltero(a)'), 
('Casado(a)'), 
('Divorciado(a)'), 
('Viudo(a)'), 
('Union libre');

INSERT INTO Funcionario (id_tipo_documento, numero_documento, nombres, apellidos, sexo, fecha_nacimiento, direccion, telefono, id_estado_civil)
VALUES 
(1, '1010101010', 'Carlos', 'Gómez', 'M', '1985-03-15', 'Calle 1 #1-01', '3001234567', 2),
(1, '2020202020', 'María', 'Pérez', 'F', '1990-07-22', 'Calle 2 #2-02', '3129876543', 1);

INSERT INTO GrupoFamiliar (id_funcionario, nombre, parentesco, fecha_nacimiento, sexo)
VALUES 
(1, 'Lucía Gómez', 'Hija', '2012-05-02', 'F'),
(1, 'Ana Gómez', 'Esposa', '1987-08-12', 'F');

INSERT INTO FormacionAcademica (id_funcionario, universidad, nivel, titulo, anio_graduacion)
VALUES 
(1, 'Universidad Nacional', 'Pregrado', 'Ingeniería de Sistemas', 2007),
(2, 'Universidad de Antioquia', 'Postgrado', 'Maestría en Gerencia', 2018);

GO


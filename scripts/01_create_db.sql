CREATE DATABASE recursos_humanos;
GO
USE recursos_humanos;
GO

CREATE TABLE TipoDocumento (
    id_tipo_documento INT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);

CREATE TABLE EstadoCivil (
    id_estado_civil INT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);

CREATE TABLE Funcionario (
    id_funcionario INT IDENTITY(1,1) PRIMARY KEY,
    id_tipo_documento INT NOT NULL,
    numero_documento VARCHAR(50) NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    sexo CHAR(1),
    fecha_nacimiento DATE,
    direccion VARCHAR(200),
    telefono VARCHAR(50),
    id_estado_civil INT,
    CONSTRAINT fk_func_tipo_doc FOREIGN KEY (id_tipo_documento) REFERENCES TipoDocumento(id_tipo_documento),
    CONSTRAINT fk_func_estado_civil FOREIGN KEY (id_estado_civil) REFERENCES EstadoCivil(id_estado_civil)
);

CREATE TABLE GrupoFamiliar (
    id_grupo_familiar INT IDENTITY(1,1) PRIMARY KEY,
    id_funcionario INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    parentesco VARCHAR(50),
    fecha_nacimiento DATE,
    sexo CHAR(1),
    FOREIGN KEY (id_funcionario) REFERENCES Funcionario(id_funcionario) ON DELETE CASCADE
);

CREATE TABLE FormacionAcademica (
    id_formacion INT IDENTITY(1,1) PRIMARY KEY,
    id_funcionario INT NOT NULL,
    universidad VARCHAR(150),
    nivel VARCHAR(100),
    titulo VARCHAR(150),
    anio_graduacion INT,
    FOREIGN KEY (id_funcionario) REFERENCES Funcionario(id_funcionario) ON DELETE CASCADE
);
GO

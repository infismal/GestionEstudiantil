-- database: ../dataBase/estudiante.sqlite

DROP TABLE IF EXISTS Math;
DROP TABLE IF EXISTS Physic;
DROP TABLE IF EXISTS Algebra;
DROP TABLE IF EXISTS Chemistry;
DROP TABLE IF EXISTS Student;

CREATE TABLE Student (
     IdStudent      INTEGER PRIMARY KEY
    ,Name           VARCHAR(50) NOT NULL
    ,LastName       VARCHAR(50) NOT NULL
    ,IdCard         INTEGER NOT NULL
    ,Career         VARCHAR(50) NOT NULL
    ,Faculty        VARCHAR(50) NOT NULL
    ,State          VARCHAR(1)  NOT NULL DEFAULT 'A'
    ,CreationDate   DATETIME    NOT NULL DEFAULT (datetime('now','localtime'))
    ,ModifiedDate   DATETIME    NOT NULL DEFAULT (datetime('now','localtime'))
);

CREATE TABLE Math (
    IdGrade INTEGER REFERENCES Student(IdStudent),
    Grade1 REAL DEFAULT '0',
    Grade2 REAL DEFAULT '0',
    Grade3 REAL DEFAULT '0',
    Grade4 REAL DEFAULT '0',
    Grade5 REAL DEFAULT '0',
    State  INTEGER DEFAULT 'A'
);

CREATE TABLE Physic (
    IdGrade INTEGER REFERENCES Student(IdStudent),
    Grade1 REAL DEFAULT '0',
    Grade2 REAL DEFAULT '0',
    Grade3 REAL DEFAULT '0',
    Grade4 REAL DEFAULT '0',
    Grade5 REAL DEFAULT '0',
    State  INTEGER DEFAULT 'A'
);

CREATE TABLE Algebra (
    IdGrade INTEGER REFERENCES Student(IdStudent),
    Grade1 REAL DEFAULT '0',
    Grade2 REAL DEFAULT '0',
    Grade3 REAL DEFAULT '0',
    Grade4 REAL DEFAULT '0',
    Grade5 REAL DEFAULT '0',
    State  INTEGER DEFAULT 'A'
);

CREATE TABLE Chemistry (
    IdGrade INTEGER REFERENCES Student(IdStudent),
    Grade1 REAL DEFAULT '0',
    Grade2 REAL DEFAULT '0',
    Grade3 REAL DEFAULT '0',
    Grade4 REAL DEFAULT '0',
    Grade5 REAL DEFAULT '0',
    State  INTEGER DEFAULT 'A'
);

INSERT INTO Student (IdStudent, Name, LastName, IdCard, Career, Faculty, State) VALUES
(20, 'Carlos', 'Mendoza',     1715438926, 'Computacion',                            'Ingenieria de Sistemas',                  'A'),
(21, 'Andrea', 'Suarez',      1738214570, 'Fisica',                                 'Ciencias',                                'A'),
(22, 'Luis',   'Ramirez',     1702958461, 'Ingenieria Civil',                       'Ingenieria Civil y Ambiental',            'A'),
(23, 'Diana',  'Castañeda',   1746732819, 'Mecatronica',                            'Ingenieria Mecanica',                     'A'),
(24, 'Marco',  'Valencia',    1721059384, 'Administracion de Empresas',             'Ciencias Administrativas',                'A'),
(25, 'Laura',  'Herrera',     1734826750, 'Ingenieria Quimica',                     'Ingenieria Quimica y Agroindustria',      'A'),
(26, 'Esteban','Morales',     1709174263, 'Petroleos',                              'Geologia y Petroleos',                    'A'),
(27, 'Paola',  'Viteri',      1752368049, 'Software',                               'Ingenieria de Sistemas',                  'A'),
(28, 'Javier', 'Cornejo',     1718605392, 'Electronica y Automatizacion',           'Ingenieria Electrica y Electronica',      'A'),
(29, 'Maria',  'Salazar',     1743182607, 'Matematica',                             'Ciencias',                                'A'),
(30, 'Ricardo','Chacon',      1706547931, 'Telecomunicaciones',                     'Ingenieria Electrica y Electronica',      'A'),
(31, 'Veronica','Borja',      1729836105, 'Ingenieria Ambiental',                   'Ingenieria Civil y Ambiental',            'A'),
(32, 'Sebastian','Paredes',   1751473820, 'Ingenieria de la Produccion',            'Ciencias Administrativas',                'A'),
(33, 'Camila', 'Reinoso',     1713769458, 'Agroindustria',                          'Ingenieria Quimica y Agroindustria',      'A'),
(34, 'Diego',  'Lopez',       1736295017, 'Economia',                               'Ciencias',                                'A'),
(35, 'Natalia','Guerrero',    1748521683, 'Ciencia de Datos e Inteligencia Artificial','Ingenieria de Sistemas',              'A'),
(36, 'Andres', 'Chavez',      1725608394, 'Geologia',                               'Geologia y Petroleos',                    'A'),
(37, 'Isabel', 'Medina',      1707354826, 'Materiales',                             'Ingenieria Mecanica',                     'A'),
(38, 'Oscar',  'Ponce',       1739187245, 'Electricidad',                           'Ingenieria Electrica y Electronica',      'A'),
(39, 'Tatiana','Gomez',       1710462538, 'Sistemas de Informacion',                'Ingenieria de Sistemas',                  'A');

INSERT INTO Math (IdGrade, Grade1, Grade2, Grade3, Grade4, Grade5) VALUES
(20, 8.5,  9.0, 7.8,  9.2, 8.0),
(21, 9.8, 10.0, 9.5, 10.0, 9.7),
(22, 6.5,  7.0, 6.8,  7.2, 6.9),
(23, 8.0,  8.5, 7.9,  8.3, 8.1),
(24, 5.5,  6.0, 5.8,  6.2, 5.9),
(25, 7.0,  7.5, 7.2,  7.8, 7.3),
(26, 6.8,  7.2, 6.5,  7.0, 6.7),
(27, 9.2,  9.5, 8.8,  9.7, 9.0),
(28, 7.5,  8.0, 7.3,  8.2, 7.8),
(29, 9.9, 10.0, 9.8, 10.0, 9.9),
(30, 7.0,  7.5, 6.8,  7.2, 7.1),
(31, 8.2,  8.8, 7.5,  8.5, 8.0),
(32, 6.0,  6.5, 5.8,  6.3, 6.1),
(33, 7.8,  8.2, 7.5,  8.0, 7.6),
(34, 8.8,  9.2, 8.5,  9.0, 8.7),
(35, 9.5,  9.8, 9.2,  9.9, 9.6),
(36, 7.2,  7.5, 6.8,  7.3, 7.0),
(37, 6.5,  7.0, 6.2,  6.8, 6.4),
(38, 8.0,  8.5, 7.8,  8.2, 8.1),
(39, 7.5,  8.0, 7.2,  7.8, 7.4);

INSERT INTO Physic (IdGrade, Grade1, Grade2, Grade3, Grade4, Grade5) VALUES
(20, 7.8,  8.2, 7.5,  8.0, 7.6),
(21, 9.5,  9.8, 9.0,  9.7, 9.3),
(22, 8.0,  8.5, 7.8,  8.2, 8.1),
(23, 9.0,  9.5, 8.8,  9.2, 9.1),
(24, 5.0,  5.5, 4.8,  5.2, 5.1),
(25, 8.5,  9.0, 8.2,  8.8, 8.4),
(26, 7.5,  8.0, 7.2,  7.8, 7.4),
(27, 8.0,  8.5, 7.8,  8.2, 8.0),
(28, 9.0,  9.5, 8.8,  9.2, 9.0),
(29, 9.5,  9.8, 9.2,  9.9, 9.6),
(30, 6.5,  7.0, 6.2,  6.8, 6.4),
(31, 7.8,  8.2, 7.5,  8.0, 7.6),
(32, 5.5,  6.0, 5.2,  5.8, 5.4),
(33, 7.0,  7.5, 6.8,  7.2, 7.1),
(34, 8.2,  8.5, 7.8,  8.3, 8.0),
(35, 9.2,  9.5, 9.0,  9.6, 9.3),
(36, 8.8,  9.2, 8.5,  9.0, 8.7),
(37, 9.0,  9.5, 8.8,  9.2, 9.0),
(38, 8.5,  9.0, 8.2,  8.8, 8.4),
(39, 7.0,  7.5, 6.8,  7.2, 7.1);

INSERT INTO Algebra (IdGrade, Grade1, Grade2, Grade3, Grade4, Grade5) VALUES
(20, 8.0,  8.5, 7.8,  8.2, 8.0),
(21, 9.2,  9.5, 9.0,  9.6, 9.3),
(22, 7.5,  8.0, 7.2,  7.8, 7.4),
(23, 8.5,  9.0, 8.2,  8.8, 8.4),
(24, 6.0,  6.5, 5.8,  6.2, 5.9),
(25, 9.0,  9.5, 8.8,  9.2, 9.0),
(26, 6.0,  6.5, 5.8,  6.2, 5.9),
(27, 9.5, 10.0, 9.2,  9.8, 9.6),
(28, 7.0,  7.5, 6.8,  7.2, 7.0),
(29, 9.8, 10.0, 9.5, 10.0, 9.7),
(30, 7.5,  8.0, 7.2,  7.8, 7.4),
(31, 7.0,  7.5, 6.8,  7.2, 7.1),
(32, 6.5,  7.0, 6.2,  6.8, 6.4),
(33, 8.0,  8.5, 7.8,  8.2, 8.0),
(34, 7.8,  8.2, 7.5,  8.0, 7.6),
(35, 9.0,  9.5, 8.8,  9.2, 9.0),
(36, 7.2,  7.5, 6.8,  7.3, 7.0),
(37, 8.8,  9.2, 8.5,  9.0, 8.7),
(38, 8.2,  8.5, 7.8,  8.3, 8.0),
(39, 8.0,  8.5, 7.8,  8.2, 8.0);

INSERT INTO Chemistry (IdGrade, Grade1, Grade2, Grade3, Grade4, Grade5) VALUES
(20, 7.5,  8.0, 7.2,  7.8, 7.4),
(21, 9.0,  9.5, 8.8,  9.2, 9.0),
(22, 6.8,  7.2, 6.5,  7.0, 6.7),
(23, 8.2,  8.5, 7.8,  8.3, 8.0),
(24, 5.5,  6.0, 5.2,  5.8, 5.4),
(25, 9.5, 10.0, 9.2,  9.8, 9.6),
(26, 8.5,  9.0, 8.2,  8.8, 8.4),
(27, 7.8,  8.2, 7.5,  8.0, 7.6),
(28, 7.2,  7.5, 6.8,  7.2, 7.0),
(29, 9.5,  9.8, 9.2,  9.9, 9.6),
(30, 6.0,  6.5, 5.8,  6.2, 5.9),
(31, 7.5,  8.0, 7.2,  7.8, 7.4),
(32, 7.0,  7.5, 6.8,  7.2, 7.1),
(33, 9.2,  9.5, 9.0,  9.6, 9.3),
(34, 8.0,  8.5, 7.8,  8.2, 8.0),
(35, 8.8,  9.2, 8.5,  9.0, 8.7),
(36, 9.0,  9.5, 8.8,  9.2, 9.0),
(37, 7.2,  7.5, 6.8,  7.2, 7.0),
(38, 7.8,  8.2, 7.5,  8.0, 7.6),
(39, 8.5,  9.0, 8.2,  8.8, 8.4);

SELECT * FROM Student;
SELECT * FROM Math;
SELECT * FROM Physic;
SELECT * FROM Algebra;
SELECT * FROM Chemistry;
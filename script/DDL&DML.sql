-- database: ../dataBase/estudiante.sqlite

PRAGMA foreign_keys = OFF;
DROP TABLE IF EXISTS Math;
DROP TABLE IF EXISTS Physic;
DROP TABLE IF EXISTS Algebra;
DROP TABLE IF EXISTS Chemistry;
DROP TABLE IF EXISTS Student;

CREATE TABLE Student (
     IdStudent      INTEGER PRIMARY KEY AUTOINCREMENT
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
    IdGrade INTEGER REFERENCES Student(IdCard),
    Grade1 REAL DEFAULT '0',
    Grade2 REAL DEFAULT '0',
    Grade3 REAL DEFAULT '0',
    Grade4 REAL DEFAULT '0',
    Grade5 REAL DEFAULT '0',
    State  INTEGER DEFAULT 'A'
);

CREATE TABLE Physic (
    IdGrade INTEGER REFERENCES Student(IdCard),
    Grade1 REAL DEFAULT '0',
    Grade2 REAL DEFAULT '0',
    Grade3 REAL DEFAULT '0',
    Grade4 REAL DEFAULT '0',
    Grade5 REAL DEFAULT '0',
    State  INTEGER DEFAULT 'A'
);

CREATE TABLE Algebra (
    IdGrade INTEGER REFERENCES Student(IdCard),
    Grade1 REAL DEFAULT '0',
    Grade2 REAL DEFAULT '0',
    Grade3 REAL DEFAULT '0',
    Grade4 REAL DEFAULT '0',
    Grade5 REAL DEFAULT '0',
    State  INTEGER DEFAULT 'A'
);

CREATE TABLE Chemistry (
    IdGrade INTEGER REFERENCES Student(IdCard),
    Grade1 REAL DEFAULT '0',
    Grade2 REAL DEFAULT '0',
    Grade3 REAL DEFAULT '0',
    Grade4 REAL DEFAULT '0',
    Grade5 REAL DEFAULT '0',
    State  INTEGER DEFAULT 'A'
);

INSERT INTO Student (Name, LastName, IdCard, Career, Faculty, State) VALUES
('Carlos', 'Mendoza',     1715438926, 'Computacion',                            'Ingenieria de Sistemas',                  'A'),
('Andrea', 'Suarez',      1738214570, 'Fisica',                                 'Ciencias',                                'A'),
('Luis',   'Ramirez',     1702958461, 'Ingenieria Civil',                       'Ingenieria Civil y Ambiental',            'A'),
('Diana',  'Castañeda',   1746732819, 'Mecatronica',                            'Ingenieria Mecanica',                     'A'),
('Marco',  'Valencia',    1721059384, 'Administracion de Empresas',             'Ciencias Administrativas',                'A'),
('Laura',  'Herrera',     1734826750, 'Ingenieria Quimica',                     'Ingenieria Quimica y Agroindustria',      'A'),
('Esteban','Morales',     1709174263, 'Petroleos',                              'Geologia y Petroleos',                    'A'),
('Paola',  'Viteri',      1752368049, 'Software',                               'Ingenieria de Sistemas',                  'A'),
('Javier', 'Cornejo',     1718605392, 'Electronica y Automatizacion',           'Ingenieria Electrica y Electronica',      'A'),
('Maria',  'Salazar',     1743182607, 'Matematica',                             'Ciencias',                                'A'),
('Ricardo','Chacon',      1706547931, 'Telecomunicaciones',                     'Ingenieria Electrica y Electronica',      'A'),
('Veronica','Borja',      1729836105, 'Ingenieria Ambiental',                   'Ingenieria Civil y Ambiental',            'A'),
('Sebastian','Paredes',   1751473820, 'Ingenieria de la Produccion',            'Ciencias Administrativas',                'A'),
('Camila', 'Reinoso',     1713769458, 'Agroindustria',                          'Ingenieria Quimica y Agroindustria',      'A'),
('Diego',  'Lopez',       1736295017, 'Economia',                               'Ciencias',                                'A'),
('Natalia','Guerrero',    1748521683, 'Ciencia de Datos e Inteligencia Artificial','Ingenieria de Sistemas',              'A'),
('Andres', 'Chavez',      1725608394, 'Geologia',                               'Geologia y Petroleos',                    'A'),
('Isabel', 'Medina',      1707354826, 'Materiales',                             'Ingenieria Mecanica',                     'A'),
('Oscar',  'Ponce',       1739187245, 'Electricidad',                           'Ingenieria Electrica y Electronica',      'A'),
('Tatiana','Gomez',       1710462538, 'Sistemas de Informacion',                'Ingenieria de Sistemas',                  'A');

INSERT INTO Math (IdGrade, Grade1, Grade2, Grade3, Grade4, Grade5) VALUES
(1715438926, 8.5,  9.0, 7.8,  9.2, 8.0),
(1738214570, 9.8, 10.0, 9.5, 10.0, 9.7),
(1702958461, 6.5,  7.0, 6.8,  7.2, 6.9),
(1746732819, 8.0,  8.5, 7.9,  8.3, 8.1),
(1721059384, 5.5,  6.0, 5.8,  6.2, 5.9),
(1734826750, 7.0,  7.5, 7.2,  7.8, 7.3),
(1709174263, 6.8,  7.2, 6.5,  7.0, 6.7),
(1752368049, 9.2,  9.5, 8.8,  9.7, 9.0),
(1718605392, 7.5,  8.0, 7.3,  8.2, 7.8),
(1743182607, 9.9, 10.0, 9.8, 10.0, 9.9),
(1706547931, 7.0,  7.5, 6.8,  7.2, 7.1),
(1729836105, 8.2,  8.8, 7.5,  8.5, 8.0),
(1751473820, 6.0,  6.5, 5.8,  6.3, 6.1),
(1713769458, 7.8,  8.2, 7.5,  8.0, 7.6),
(1736295017, 8.8,  9.2, 8.5,  9.0, 8.7),
(1748521683, 9.5,  9.8, 9.2,  9.9, 9.6),
(1725608394, 7.2,  7.5, 6.8,  7.3, 7.0),
(1707354826, 6.5,  7.0, 6.2,  6.8, 6.4),
(1739187245, 8.0,  8.5, 7.8,  8.2, 8.1),
(1710462538, 7.5,  8.0, 7.2,  7.8, 7.4);

INSERT INTO Physic (IdGrade, Grade1, Grade2, Grade3, Grade4, Grade5) VALUES
(1715438926, 7.8,  8.2, 7.5,  8.0, 7.6),
(1738214570, 9.5,  9.8, 9.0,  9.7, 9.3),
(1702958461, 8.0,  8.5, 7.8,  8.2, 8.1),
(1746732819, 9.0,  9.5, 8.8,  9.2, 9.1),
(1721059384, 5.0,  5.5, 4.8,  5.2, 5.1),
(1734826750, 8.5,  9.0, 8.2,  8.8, 8.4),
(1709174263, 7.5,  8.0, 7.2,  7.8, 7.4),
(1752368049, 8.0,  8.5, 7.8,  8.2, 8.0),
(1718605392, 9.0,  9.5, 8.8,  9.2, 9.0),
(1743182607, 9.5,  9.8, 9.2,  9.9, 9.6),
(1706547931, 6.5,  7.0, 6.2,  6.8, 6.4),
(1729836105, 7.8,  8.2, 7.5,  8.0, 7.6),
(1751473820, 5.5,  6.0, 5.2,  5.8, 5.4),
(1713769458, 7.0,  7.5, 6.8,  7.2, 7.1),
(1736295017, 8.2,  8.5, 7.8,  8.3, 8.0),
(1748521683, 9.2,  9.5, 9.0,  9.6, 9.3),
(1725608394, 8.8,  9.2, 8.5,  9.0, 8.7),
(1707354826, 9.0,  9.5, 8.8,  9.2, 9.0),
(1739187245, 8.5,  9.0, 8.2,  8.8, 8.4),
(1710462538, 7.0,  7.5, 6.8,  7.2, 7.1);

INSERT INTO Algebra (IdGrade, Grade1, Grade2, Grade3, Grade4, Grade5) VALUES
(1715438926, 8.0,  8.5, 7.8,  8.2, 8.0),
(1738214570, 9.2,  9.5, 9.0,  9.6, 9.3),
(1702958461, 7.5,  8.0, 7.2,  7.8, 7.4),
(1746732819, 8.5,  9.0, 8.2,  8.8, 8.4),
(1721059384, 6.0,  6.5, 5.8,  6.2, 5.9),
(1734826750, 9.0,  9.5, 8.8,  9.2, 9.0),
(1709174263, 6.0,  6.5, 5.8,  6.2, 5.9),
(1752368049, 9.5, 10.0, 9.2,  9.8, 9.6),
(1718605392, 7.0,  7.5, 6.8,  7.2, 7.0),
(1743182607, 9.8, 10.0, 9.5, 10.0, 9.7),
(1706547931, 7.5,  8.0, 7.2,  7.8, 7.4),
(1729836105, 7.0,  7.5, 6.8,  7.2, 7.1),
(1751473820, 6.5,  7.0, 6.2,  6.8, 6.4),
(1713769458, 8.0,  8.5, 7.8,  8.2, 8.0),
(1736295017, 7.8,  8.2, 7.5,  8.0, 7.6),
(1748521683, 9.0,  9.5, 8.8,  9.2, 9.0),
(1725608394, 7.2,  7.5, 6.8,  7.3, 7.0),
(1707354826, 8.8,  9.2, 8.5,  9.0, 8.7),
(1739187245, 8.2,  8.5, 7.8,  8.3, 8.0),
(1710462538, 8.0,  8.5, 7.8,  8.2, 8.0);

INSERT INTO Chemistry (IdGrade, Grade1, Grade2, Grade3, Grade4, Grade5) VALUES
(1715438926, 7.5,  8.0, 7.2,  7.8, 7.4),
(1738214570, 9.0,  9.5, 8.8,  9.2, 9.0),
(1702958461, 6.8,  7.2, 6.5,  7.0, 6.7),
(1746732819, 8.2,  8.5, 7.8,  8.3, 8.0),
(1721059384, 5.5,  6.0, 5.2,  5.8, 5.4),
(1734826750, 9.5, 10.0, 9.2,  9.8, 9.6),
(1709174263, 8.5,  9.0, 8.2,  8.8, 8.4),
(1752368049, 7.8,  8.2, 7.5,  8.0, 7.6),
(1718605392, 7.2,  7.5, 6.8,  7.2, 7.0),
(1743182607, 9.5,  9.8, 9.2,  9.9, 9.6),
(1706547931, 6.0,  6.5, 5.8,  6.2, 5.9),
(1729836105, 7.5,  8.0, 7.2,  7.8, 7.4),
(1751473820, 7.0,  7.5, 6.8,  7.2, 7.1),
(1713769458, 9.2,  9.5, 9.0,  9.6, 9.3),
(1736295017, 8.0,  8.5, 7.8,  8.2, 8.0),
(1748521683, 8.8,  9.2, 8.5,  9.0, 8.7),
(1725608394, 9.0,  9.5, 8.8,  9.2, 9.0),
(1707354826, 7.2,  7.5, 6.8,  7.2, 7.0),
(1739187245, 7.8,  8.2, 7.5,  8.0, 7.6),
(1710462538, 8.5,  9.0, 8.2,  8.8, 8.4);

PRAGMA foreign_keys = ON;
SELECT ModifiedDate FROM Student WHERE IdCard = 1715438926 AND State = 'A';
SELECT * FROM Student;
SELECT * FROM Math;
SELECT * FROM Physic;
SELECT * FROM Algebra;
SELECT * FROM Chemistry;
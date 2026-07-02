-- database: /SistemaGestionEstudiantil/dataBase/estudiante.sqlite

DROP TABLE IF EXISTS Student;
DROP TABLE IF EXISTS Mate;
DROP TABLE IF EXISTS Physic;
DROP TABLE IF EXISTS Algebra;
DROP TABLE IF EXISTS Quimic;
CREATE TABLE Student (
     IdStudent      INTEGER PRIMARY KEY
    ,Name           VARCHAR(50) NOT NULL
    ,LastName       VARCHAR(50) NOT NULL
    ,IdCard         INTEGER NOT NULL
    ,Career        VARCHAR(50) NOT NULL
    ,Faculty        VARCHAR(50) NOT NULL
    ,State          VARCHAR(1)  NOT NULL DEFAULT 'A'
    ,CreationDate   DATETIME    NOT NULL DEFAULT (datetime('now','localtime'))
    ,ModifiedDate   DATETIME    NOT NULL DEFAULT (datetime('now','localtime'))
);

CREATE TABLE Mate(
	IdGrade INTEGER REFERENCES Student(IdStudent)
	,Grade1 REAL DEFAULT '0'
	,Grade2 REAL DEFAULT '0'
	,Grade3 REAL DEFAULT '0'
	,Grade4 REAL DEFAULT '0'
	,Grade5 REAL DEFAULT '0'
	,State INTEGER DEFAULT 'A'
);
CREATE TABLE Physic(
	IdGrade INTEGER REFERENCES Student(IdStudent)
	,Grade1 REAL DEFAULT '0'
	,Grade2 REAL DEFAULT '0'
	,Grade3 REAL DEFAULT '0'
	,Grade4 REAL DEFAULT '0'
	,Grade5 REAL DEFAULT '0'
	,State INTEGER DEFAULT 'A'
);
CREATE TABLE Algebra(
	IdGrade INTEGER REFERENCES Student(IdStudent)
	,Grade1 REAL DEFAULT '0'
	,Grade2 REAL DEFAULT '0'
	,Grade3 REAL DEFAULT '0'
	,Grade4 REAL DEFAULT '0'
	,Grade5 REAL DEFAULT '0'
	,State INTEGER DEFAULT 'A'
);
CREATE TABLE Quimic(
	IdGrade INTEGER REFERENCES Student(IdStudent)
	,Grade1 REAL DEFAULT '0'
	,Grade2 REAL DEFAULT '0'
	,Grade3 REAL DEFAULT '0'
	,Grade4 REAL DEFAULT '0'
	,Grade5 REAL DEFAULT '0'
	,State INTEGER DEFAULT 'A'
);
INSERT INTO Student (IdStudent,Name, LastName, IdCard, Career, Faculty, State) VALUES 
(20,'Juan', 'Perez', 1712345678, 'Ingeniería en Computación', 'Sistemas', 'A'),
(21,'Ana', 'Lopez', 1787654321, 'Ingeniería en Computación','Sistemas', 'A'),
(22,'Pedro', 'Ruiz', 1700001111, 'Redes y Telecomunicaciones','Sistemas', 'A'),
(23,'Maria', 'Gomez', 1722223333, 'Ingeniería de Software','Sistemas', 'A');

INSERT INTO Mate (IdGrade,Grade1,Grade2,Grade3,Grade4,Grade5) VALUES
(20,9.5,10,8.5,10,7.7),
(21,9.5,10,8.5,10,7.7),
(22,9.5,10,8.5,10,7.7),
(23,9.5,10,8.5,10,7.7);
INSERT INTO Physic (IdGrade,Grade1,Grade2,Grade3,Grade4,Grade5) VALUES
(20,9.5,10,8.5,10,7.7),
(21,9.5,10,8.5,10,7.7),
(22,9.5,10,8.5,10,7.7),
(23,9.5,10,8.5,10,7.7);
INSERT INTO Algebra (IdGrade,Grade1,Grade2,Grade3,Grade4,Grade5) VALUES
(20,9.5,10,8.5,10,7.7),
(21,9.5,10,8.5,10,7.7),
(22,9.5,10,8.5,10,7.7),
(23,9.5,10,8.5,10,7.7);
INSERT INTO Quimic (IdGrade,Grade1,Grade2,Grade3,Grade4,Grade5) VALUES
(20,9.5,10,8.5,10,7.7),
(21,9.5,10,8.5,10,7.7),
(22,9.5,10,8.5,10,7.7),
(23,9.5,10,8.5,10,7.7);

SELECT * FROM Mate;
SELECT * FROM Physic;
SELECT * FROM Algebra;
SELECT * FROM Quimic;
SELECT * FROM Student;
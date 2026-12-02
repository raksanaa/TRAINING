CREATE DATABASE TrainingDB;
USE TrainingDB;

CREATE TABLE Trainer_Module (
    Trainer VARCHAR(50) PRIMARY KEY,
    Module VARCHAR(50)
);

CREATE TABLE Learner_Trainer (
    Learner VARCHAR(50),
    Trainer VARCHAR(50),
    PRIMARY KEY (Learner, Trainer),
    FOREIGN KEY (Trainer)
    REFERENCES Trainer_Module(Trainer)
);

INSERT INTO Trainer_Module VALUES
('Suresh', 'C Programming'),
('Meena', 'Python'),
('Karthik', 'SQL');

INSERT INTO Learner_Trainer VALUES
('Anu', 'Suresh'),
('Bala', 'Meena'),
('Anu', 'Meena'),
('Divya', 'Karthik');

SELECT * FROM Trainer_Module;


SELECT
    L.Learner,
    L.Trainer,
    T.Module
FROM Learner_Trainer L
INNER JOIN Trainer_Module T
ON L.Trainer = T.Trainer;
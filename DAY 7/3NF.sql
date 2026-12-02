CREATE DATABASE CollegeDB;
USE CollegeDB;

CREATE TABLE Division (
    Division_ID VARCHAR(10) PRIMARY KEY,
    Division_Name VARCHAR(50)
);

CREATE TABLE Staff (
    Staff_ID INT PRIMARY KEY,
    Staff_Name VARCHAR(50),
    Division_ID VARCHAR(10),
    FOREIGN KEY (Division_ID)
    REFERENCES Division(Division_ID)
);

INSERT INTO Division VALUES
('V1', 'Computer Science'),
('V2', 'Electronics'),
('V3', 'Mechanical');

INSERT INTO Staff VALUES
(201, 'Rahul', 'V1'),
(202, 'Sneha', 'V2'),
(203, 'Ajay', 'V1'),
(204, 'Divya', 'V3');

SELECT * FROM Division;

SELECT * FROM Staff;

SELECT
    S.Staff_ID,
    S.Staff_Name,
    D.Division_ID,
    D.Division_Name
FROM Staff S
INNER JOIN Division D
ON S.Division_ID = D.Division_ID;
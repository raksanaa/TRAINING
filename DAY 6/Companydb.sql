CREATE DATABASE companydatabase;
USE companydatabase;

CREATE TABLE Staff (
    staff_id INT PRIMARY KEY,
    staff_name VARCHAR(50),
    salary INT,
    dept_id INT
);

CREATE TABLE Department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50)
);

ALTER TABLE Staff
ADD FOREIGN KEY (dept_id) REFERENCES Department(dept_id);

INSERT INTO Department VALUES
(101, 'IT'),
(102, 'Finance'),
(103, 'HR');

SELECT * FROM Department;

INSERT INTO Staff VALUES
(1, 'Arun', 60000, 102),
(2, 'Priya', 86000, 102),
(3, 'Vasu', 20000, 101),
(4, 'Pooja', 50000, 101);

SELECT * FROM Staff;




SELECT
    s.staff_id,
    s.staff_name,
    s.salary,
    d.dept_name
FROM Staff s
INNER JOIN Department d
ON s.dept_id = d.dept_id;




SELECT
    s.staff_id,
    s.staff_name,
    s.salary,
    d.dept_name
FROM Staff s
LEFT JOIN Department d
ON s.dept_id = d.dept_id;




SELECT
    s.staff_id,
    s.staff_name,
    s.salary,
    d.dept_name
FROM Staff s
RIGHT JOIN Department d
ON s.dept_id = d.dept_id;



SELECT
    s.staff_id,
    s.staff_name,
    s.salary,
    d.dept_name
FROM Staff s
LEFT JOIN Department d
ON s.dept_id = d.dept_id
UNION
SELECT
    s.staff_id,
    s.staff_name,
    s.salary,
    d.dept_name
FROM Staff s
RIGHT JOIN Department d
ON s.dept_id = d.dept_id;




CREATE TABLE Project (
    project_id INT PRIMARY KEY,
    project_name VARCHAR(50),
    staff_id INT,
    FOREIGN KEY (staff_id) REFERENCES Staff(staff_id)
);

INSERT INTO Project VALUES
(1, 'AI Project', 1),
(2, 'Web Development', 2),
(3, 'Data Analysis', 3),
(4, 'Cloud Project', 4);

SELECT
    s.staff_name,
    s.salary,
    d.dept_name,
    p.project_name
FROM Staff s
INNER JOIN Department d
ON s.dept_id = d.dept_id
INNER JOIN Project p
ON s.staff_id = p.staff_id;
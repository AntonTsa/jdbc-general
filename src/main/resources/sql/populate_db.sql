INSERT INTO WORKER (ID, NAME, BIRTHDAY, LEVEL, SALARY) VALUES
(1, 'Ivan Petrenko', DATE '1998-03-15', 'Trainee', 900),
(2, 'Olena Kovalenko', DATE '1990-07-22', 'Junior', 1800),
(3, 'Serhii Melnyk', DATE '1985-11-02', 'Middle', 4200),
(4, 'Kateryna Bondar', DATE '1988-05-10', 'Senior', 7200),
(5, 'Andriy Shevchenko', DATE '1995-12-01', 'Junior', 2500),
(6, 'Mykola Horbunov', DATE '1982-01-20', 'Senior', 12000),
(7, 'Sofia Lysenko', DATE '1999-09-09', 'Trainee', 1000),
(8, 'Dmytro Kovtun', DATE '1992-04-04', 'Middle', 5100),
(9, 'Olha Marchenko', DATE '1994-06-18', 'Middle', 3500),
(10, 'Pavlo Kravets', DATE '1987-02-28', 'Senior', 8000);

INSERT INTO CLIENT (ID, NAME) VALUES
(1, 'Client A Ltd.'),
(2, 'Client B LLC'),
(3, 'Client C GmbH'),
(4, 'Client D Inc.'),
(5, 'Client E SA');

INSERT INTO PROJECT (ID, NAME, CLIENT_ID, START_DATE, FINISH_DATE) VALUES
(1, 'Project A', 2, DATE '2020-01-01', DATE '2020-02-01'),
(2, 'Project B', 5, DATE '2019-03-15', DATE '2019-09-15'),
(3, 'Project C', 1, DATE '2018-06-01', DATE '2019-06-01'),
(4, 'Project D', 2, DATE '2021-01-10', DATE '2021-04-10'),
(5, 'Project E', 2, DATE '2017-05-01', DATE '2020-05-01'),
(6, 'Project F', 3, DATE '2022-02-01', DATE '2022-03-05'),
(7, 'Project G', 4, DATE '2016-07-01', DATE '2018-12-01'),
(8, 'Project H', 4, DATE '2015-01-01', DATE '2016-01-01'),
(9, 'Project I', 5, DATE '2014-09-01', DATE '2015-02-01'),
(10, 'Project J', 5, DATE '2013-01-15', DATE '2020-02-15');

INSERT INTO PROJECT_WORKER (PROJECT_ID, WORKER_ID) VALUES
(1, 1),
(2, 2),
(2, 3),
(3, 3),
(3, 4),
(3, 6),
(3, 8),
(3, 10),
(4, 5),
(5, 4),
(5, 6),
(5, 9),
(5, 10),
(6, 7),
(6, 1),
(7, 2),
(7, 3),
(7, 8),
(8, 9),
(8, 5),
(9, 2),
(10, 1),
(10, 2),
(10, 3),
(10, 4),
(10, 6);
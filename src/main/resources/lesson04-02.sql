DROP TABLE IF EXISTS users;

CREATE TABLE users
(
    id          bigserial,
    name        varchar(100),
    password    varchar(50),
    role        varchar(50),
    game_point  bigint,
    date_create date
);

INSERT INTO users (name, password, role, game_point, date_create)
VALUES ('admin', '456', 'ADMIN', 12, '2025-08-07'),
       ('alisa', '123', 'ADMIN', 15, '2025-08-08'),
       ('bob', '789', 'USER', 18, '2025-08-09'),
       ('mike', 'qwert', 'ADMIN', 5, '2025-09-11'),
       ('elon', 'musk', 'ADMIN', 100, '2025-09-22'),
       ('olga', 'oooo', 'USER', 8, '2025-09-22'),
       ('inga', 'musk', 'USER', 11, '2025-09-22'),
       ('oleg', 'musk', 'ADMIN', 23, '2025-09-22'),
       ('michael', 'zxcvb', 'GUEST', 10, '2025-10-03');


SELECT id          "Ай Ди",
       name AS     n,
       date_create dc,
       game_point  s
  FROM users
 WHERE id >= 2
 ORDER BY id DESC
OFFSET 2 LIMIT 5
;
UPDATE public.users
   SET password = 'popov'
 WHERE id = 8;

SELECT id          "Ай Ди",
       name AS     n,
       date_create dc,
       game_point  s
  FROM users
 ORDER BY id;

DELETE
  FROM users
 WHERE id = 8;

SELECT id,
       name,
       game_point,
       CASE
           WHEN game_point > (SELECT AVG(game_point)
                                FROM users) THEN 'Winner'
           ELSE 'Loser'
           END Result
  FROM users;

SELECT COUNT(id)       "COUNT",
       AVG(game_point) "AVG",
       SUM(game_point) "SUM",
       MAX(game_point) "MAX",
       MIN(game_point) "MIN",
       role            "ROLE"
  FROM users
 GROUP BY role;



SELECT COUNT(id)       "COUNT",
       AVG(game_point) "AVG",
       SUM(game_point) "SUM",
       MAX(game_point) "MAX",
       MIN(game_point) "MIN",
       role            "ROLE"
  FROM users
 GROUP BY role
HAVING SUM(game_point) < (SELECT avg(game_point)
                            FROM users)
 ORDER BY "SUM" DESC ;

SELECT * FROM users
WHERE id IN (SELECT id FROM users WHERE id>2 and id<8);





DROP TABLE IF EXISTS users;

CREATE TABLE users
(
    id          bigserial,
    name        varchar(100),
    password    varchar(50),
    game_point  bigint,
    date_create date
);

INSERT INTO users (name, password, game_point, date_create)
VALUES ('admin', '456', 12, '2025-08-07'),
       ('alisa', '123', 15, '2025-08-08'),
       ('bob', '789', 18, '2025-08-09'),
       ('mike', 'qwert', 5, '2025-09-11'),
       ('elon', 'musk', 100, '2025-09-22'),
       ('olga', 'oooo', 8, '2025-09-22'),
       ('inga', 'musk', 11, '2025-09-22'),
       ('oleg', 'musk', 23, '2025-09-22'),
       ('michael', 'zxcvb', 10, '2025-10-03');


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
  FROM users ORDER BY id;

DELETE
  FROM users
 WHERE id = 8;



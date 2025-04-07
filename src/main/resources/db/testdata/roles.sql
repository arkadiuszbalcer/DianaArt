
-- Wstawianie relacji uzytkownikow i rol do tabeli user_roles
insert into user_role (name, description)
values
    ('ADMIN', 'pelne uprawnienia'),
    ('USER', 'podstawowe uprawnienia, mozliwosc oddawania glosow'),
    ('EDITOR', 'podstawowe uprawnienia + mozliwosc zarzadzania tresciami');

CREATE TABLE film(
id SERIAL PRIMARY KEY,
titre VARCHAR(155),
categorie VARCHAR(155),
duree DECIMAL
)

CREATE TABLE spectateur(
id SERIAL PRIMARY KEY,
nom VARCHAR(155),
email VARCHAR(155)
)

CREATE TABLE seance(
id SERIAL PRIMARY KEY,
salle VARCHAR(155),
capacite int
)



CREATE TABLE reservation(
id SERIAL PRIMARY KEY,
seatNumber int,
pay boolean,
seance_id int,
spectateur_id int,

FOREIGN KEY (seance_id) REFERENCES seance(id),
FOREIGN KEY (spectateur_id) REFERENCES  spectateur(id)
);


CREATE TABLE ticket(
id SERIAL PRIMARY KEY,
reservation_id int,
prix DECIMAL,


FOREIGN KEY (reservation_id) REFERENCES reservation(id)
);
-- Comptes utilisateurs (admins et coachs) : entité User
CREATE TABLE users (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    email         VARCHAR(255) NOT NULL,
    password_hash VARCHAR(255),          -- NULL tant qu'un coach invité n'a pas choisi son mot de passe
    first_name    VARCHAR(255),
    last_name     VARCHAR(255),
    role          VARCHAR(20)  NOT NULL, -- ADMIN, COACH
    status        VARCHAR(20)  NOT NULL, -- INVITED, ACTIVE, ARCHIVED
    CONSTRAINT pk_users PRIMARY KEY (id),
    CONSTRAINT uk_users_email UNIQUE (email)
);

-- Profil professionnel d'un coach : entité CoachProfile
-- user_id est à la fois la clé primaire et la clé étrangère vers users (@MapsId)
CREATE TABLE coach_profile (
    user_id     BIGINT        NOT NULL,
    siret       VARCHAR(14),
    iban        VARCHAR(34),
    street      VARCHAR(255),
    zip_code    VARCHAR(255),
    city        VARCHAR(255),
    hourly_rate DECIMAL(10, 2),          -- NULL tant que l'admin ne l'a pas défini
    CONSTRAINT pk_coach_profile PRIMARY KEY (user_id),
    CONSTRAINT fk_coach_profile_user FOREIGN KEY (user_id) REFERENCES users (id)
);

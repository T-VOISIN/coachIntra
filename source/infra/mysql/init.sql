-- Une base par microservice (pattern "database per service").
-- Ajouter une ligne ici à chaque nouveau service.
-- notification-service n'a pas de base : il ne fait qu'envoyer des e-mails.
CREATE DATABASE IF NOT EXISTS user_db;
CREATE DATABASE IF NOT EXISTS client_db;
CREATE DATABASE IF NOT EXISTS session_db;
CREATE DATABASE IF NOT EXISTS billing_db;

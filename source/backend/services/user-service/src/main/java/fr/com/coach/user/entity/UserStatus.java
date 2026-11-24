package fr.com.coach.user.entity;

/**
 * Où en est le compte d'un utilisateur.
 */
public enum UserStatus {
    /** Invité par un admin, n'a pas encore choisi son mot de passe. */
    INVITED,
    /** Compte activé, peut se connecter. */
    ACTIVE,
    /** Parti de la structure : ne peut plus se connecter, mais son historique (séances, factures) est conservé. */
    ARCHIVED
}

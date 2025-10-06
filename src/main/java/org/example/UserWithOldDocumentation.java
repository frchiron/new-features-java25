package org.example;

/**
 * Représente un utilisateur du système.
 * <p>
 * Un utilisateur contient :
 * <ul>
 *   <li>Un identifiant unique</li>
 *   <li>Un nom complet</li>
 *   <li>Une adresse email</li>
 *   <li>Un rôle (<code>ADMIN</code> ou <code>USER</code>)</li>
 * </ul>
 * <p>
 * <b>Exemple de création :</b>
 * <pre>{@code
 * User user = new User(
 *     1,
 *     "Alice Dupont",
 *     "alice@example.com",
 *     Role.USER
 * );
 * }</pre>
 * <p>
 * <i>Note :</i> Ce record est immutable.
 *
 * @param id l'identifiant unique (doit être &gt; 0)
 * @param name le nom complet (ne doit pas être vide)
 * @param email l'adresse email (format valide)
 * @param role le rôle de l'utilisateur
 */
public record UserWithOldDocumentation(int id, String name, String email, Role role) {

    /**
     * Vérifie si l'utilisateur est un administrateur.
     * <p>
     * <b>Exemple :</b>
     * <pre>{@code
     * if (user.isAdmin()) {
     *     System.out.println("Accès autorisé");
     * }
     * }</pre>
     *
     * @return <code>true</code> si le rôle est <code>ADMIN</code>
     */
    public boolean isAdmin() {
        return role == Role.ADMIN;
    }
}

/**
 * Énumération des rôles utilisateur.
 */
enum Role {
    /** Rôle administrateur avec tous les droits */
    ADMIN,
    /** Rôle utilisateur standard */
    USER
}
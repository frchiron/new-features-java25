package org.example;

/// # Utilisateur du système
///
/// Un utilisateur contient :
/// - Un identifiant unique
/// - Un nom complet
/// - Une adresse email
/// - Un rôle (`ADMIN` ou `USER`)
///
/// **Exemple de création :**
/// ```java
/// User user = new User(
///     1,
///     "Alice Dupont",
///     "alice@example.com",
///     Role.USER
/// );
/// ```
///
/// *Note :* Ce record est immutable.
///
/// @param id l'identifiant unique (doit être > 0)
/// @param name le nom complet (ne doit pas être vide)
/// @param email l'adresse email (format valide)
/// @param role le rôle de l'utilisateur
public record UserWithNewDocumentation(int id, String name, String email, RoleWithNewDocumentation role) {

    /// Vérifie si l'utilisateur est un administrateur.
    ///
    /// **Exemple :**
    /// ```java
    /// if (user.isAdmin()) {
    ///     System.out.println("Accès autorisé");
    /// }
    /// ```
    ///
    /// @return `true` si le rôle est `ADMIN`
    public boolean isAdmin() {
        return role == RoleWithNewDocumentation.ADMIN;
    }
}

/// Énumération des rôles utilisateur.
enum RoleWithNewDocumentation {
    /// Rôle administrateur avec tous les droits
    ADMIN,
    /// Rôle utilisateur standard
    USER
}
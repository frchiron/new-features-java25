package org.example;

/// TODO 1: Ajouter un titre principal avec #
/// Titre: "Produit E-Commerce"
///
/// TODO 2: Ajouter une description
/// "Cette classe représente un produit dans un système e-commerce."
///
/// TODO 3: Ajouter une liste à puces des informations d'un produit:
/// - Identifiant unique
/// - Nom du produit
/// - Prix en euros
/// - Stock disponible
/// - Catégorie
///
/// TODO 4: Ajouter un exemple de création avec triple backticks
/// Créer un produit "Laptop", prix 999.99, stock 10, catégorie ELECTRONICS
///
/// TODO 5: Ajouter une note importante avec >
/// "Les prix incluent la TVA"
///
/// @param id l'identifiant unique
/// @param name le nom du produit
/// @param price le prix en euros
/// @param stock le stock disponible
/// @param category la catégorie du produit
public record Product(int id, String name, double price, int stock, Category category) {

    /// TODO 6: Documenter cette méthode
    /// - Ajouter un titre de section avec ##: "Vérification de disponibilité"
    /// - Expliquer ce que fait la méthode
    /// - Ajouter un exemple avec triple backticks
    /// - Montrer les deux cas: disponible et non disponible
    ///
    /// @return `true` si le stock est > 0
    public boolean isAvailable() {
        return stock > 0;
    }

    /// TODO 7: Documenter cette méthode avec un tableau
    /// - Titre: "Application d'une réduction"
    /// - Ajouter un tableau Markdown avec 3 colonnes:
    ///   | Réduction | Prix original | Nouveau prix |
    ///   |-----------|---------------|--------------|
    ///   | 10%       | 100.00€       | 90.00€       |
    ///   | 20%       | 100.00€       | 80.00€       |
    ///   | 50%       | 100.00€       | 50.00€       |
    /// - Ajouter un warning avec ⚠️ : la réduction doit être entre 0 et 100
    /// - Ajouter un exemple de code
    ///
    /// @param discountPercent le pourcentage de réduction (0-100)
    /// @return le prix après réduction
    /// @throws IllegalArgumentException si la réduction n'est pas entre 0 et 100
    public double applyDiscount(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException(
                    "La réduction doit être entre 0 et 100"
            );
        }
        return price * (1 - discountPercent / 100);
    }

    /// TODO 8: Documenter cette méthode
    /// - Expliquer que ça calcule le prix total pour une quantité
    /// - Formule en gras: **Prix total = prix × quantité**
    /// - Ajouter un exemple
    /// - Ajouter une note: vérifie que la quantité ne dépasse pas le stock
    ///
    /// @param quantity la quantité souhaitée
    /// @return le prix total
    /// @throws IllegalArgumentException si quantité > stock ou < 1
    public double calculateTotal(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("La quantité doit être >= 1");
        }
        if (quantity > stock) {
            throw new IllegalArgumentException(
                    "Quantité demandée (" + quantity + ") > stock disponible (" + stock + ")"
            );
        }
        return price * quantity;
    }

    /// TODO 9: Documenter cette méthode avec une liste numérotée
    /// Titre: "Mise à jour du stock"
    /// Processus:
    /// 1. Vérifie que la quantité vendue est valide
    /// 2. Soustrait du stock
    /// 3. Retourne le nouveau produit avec stock mis à jour
    ///
    /// Ajouter un exemple montrant avant/après
    ///
    /// @param soldQuantity la quantité vendue
    /// @return un nouveau Product avec le stock mis à jour
    /// @throws IllegalArgumentException si pas assez de stock
    public Product sell(int soldQuantity) {
        if (soldQuantity > stock) {
            throw new IllegalArgumentException("Stock insuffisant");
        }
        return new Product(id, name, price, stock - soldQuantity, category);
    }
}

/// TODO 10: Documenter cette énumération
/// Titre: "Catégories de produits"
/// Liste des catégories avec leur description en utilisant /// pour chaque constante
enum Category {
    /// TODO: Ajouter description pour ELECTRONICS
    /// "📱 Appareils électroniques (téléphones, ordinateurs, etc.)"
    ELECTRONICS,

    /// TODO: Ajouter description pour CLOTHING
    /// "👕 Vêtements et accessoires"
    CLOTHING,

    /// TODO: Ajouter description pour FOOD
    /// "🍎 Produits alimentaires"
    FOOD,

    /// TODO: Ajouter description pour BOOKS
    /// "📚 Livres et publications"
    BOOKS
}

/// TODO 11: Créer une classe de test Main avec documentation
/// - Titre: "Tests et exemples"
/// - Expliquer que cette classe montre des exemples d'utilisation
/// - Ajouter un exemple complet dans la doc
class Main {
    public static void main(String[] args) {
        // Créer quelques produits
        Product laptop = new Product(
                1,
                "Laptop Pro",
                999.99,
                10,
                Category.ELECTRONICS
        );

        Product tshirt = new Product(
                2,
                "T-Shirt Blue",
                29.99,
                50,
                Category.CLOTHING
        );

        // TODO: Tester les méthodes et afficher les résultats
        System.out.println("Produit: " + laptop.name());
        System.out.println("Prix: " + laptop.price() + "€");
        System.out.println("Disponible: " + laptop.isAvailable());

        // Appliquer une réduction
        double discountedPrice = laptop.applyDiscount(20);
        System.out.println("Prix avec 20% de réduction: " + discountedPrice + "€");

        // Calculer un total
        double total = laptop.calculateTotal(3);
        System.out.println("Prix pour 3 unités: " + total + "€");

        // Vendre un produit
        Product updatedLaptop = laptop.sell(2);
        System.out.println("Stock après vente de 2: " + updatedLaptop.stock());
    }
}
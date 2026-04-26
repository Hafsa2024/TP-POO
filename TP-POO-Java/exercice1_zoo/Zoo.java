// ============================================================
//  TP 01 – Exercice 1.1 : Gestion d'animaux dans un Zoo
//  ENSA-BM  |  Pr. BE.ELBAGHAZAOUI
// ============================================================

// 1. Classe abstraite Animal
abstract class Animal {
    private String nom;   // Encapsulation : attribut privé

    public Animal(String nom) {
        this.nom = nom;
    }

    // Getter (accès contrôlé à l'attribut privé)
    public String getNom() {
        return nom;
    }

    // Méthode abstraite : chaque sous-classe DOIT l'implémenter (Abstraction)
    public abstract void faireDuBruit();
}

// ---------------------------------------------------------------
// 2. Classe Mammifere – hérite d'Animal (Héritage)
// ---------------------------------------------------------------
class Mammifere extends Animal {

    public Mammifere(String nom) {
        super(nom);   // Appel au constructeur parent
    }

    @Override  // Redéfinition de méthode (Polymorphisme)
    public void faireDuBruit() {
        System.out.println(getNom() + " grogne.");
    }
}

// ---------------------------------------------------------------
// 3. Classe Oiseau – hérite d'Animal (Héritage)
// ---------------------------------------------------------------
class Oiseau extends Animal {

    public Oiseau(String nom) {
        super(nom);
    }

    @Override  // Redéfinition de méthode (Polymorphisme)
    public void faireDuBruit() {
        System.out.println(getNom() + " chante.");
    }

    // Question 5 : Méthode spécifique aux oiseaux
    public void voler() {
        System.out.println("L'oiseau vole.");
    }
}

// ---------------------------------------------------------------
// 4. Classe principale – démontre le Polymorphisme
// ---------------------------------------------------------------
public class Zoo {
    public static void main(String[] args) {

        // Polymorphisme : référence de type Animal, objet de type Mammifere/Oiseau
        Animal tigre     = new Mammifere("Tigre");
        Animal perroquet = new Oiseau("Perroquet");

        tigre.faireDuBruit();      // → Tigre grogne.
        perroquet.faireDuBruit();  // → Perroquet chante.

        // Question 6 : cast pour accéder à voler() propre à Oiseau
        Oiseau perroquetOiseau = (Oiseau) perroquet;
        perroquetOiseau.voler(); // → L'oiseau vole.
    }
}

// ============================================================
//  RÉPONSES THÉORIQUES (commentaires)
// ============================================================
//
// Q1 – ENCAPSULATION :
//   L'attribut `nom` est déclaré `private` dans Animal.
//   On ne peut y accéder que via le getter public `getNom()`.
//   Cela protège la donnée contre des modifications non contrôlées.
//
// Q2 – HÉRITAGE :
//   `Mammifere extends Animal` et `Oiseau extends Animal`.
//   Les deux sous-classes héritent de l'attribut `nom` et de
//   la méthode `getNom()` sans les redéclarer.
//   Mot-clé Java : extends
//
// Q3 – ABSTRACTION :
//   La classe `Animal` est déclarée `abstract` → impossible de
//   l'instancier directement. La méthode `faireDuBruit()` est
//   également abstraite, forçant chaque sous-classe à fournir
//   son implémentation concrète.
//
// Q4 – POLYMORPHISME :
//   Dans main(), `tigre` et `perroquet` sont de type Animal mais
//   pointent vers des objets différents. Appeler faireDuBruit()
//   produit un comportement différent selon l'objet réel.
//   C'est le polymorphisme de sous-type (liaison dynamique).
//
// Q7 – MOTS-CLÉS :
//   Héritage          → extends
//   Redéfinition      → @Override
//   Abstraction       → abstract (classe et méthode)
//   Constructeur parent → super(nom)

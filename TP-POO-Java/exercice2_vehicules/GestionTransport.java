// ============================================================
//  TP 01 – Exercice 1.2 : Gestion de Véhicules
//  ENSA-BM  |  Pr. BE.ELBAGHAZAOUI
// ============================================================

// 1. Classe abstraite Vehicule
abstract class Vehicule {
    // Encapsulation : attributs privés
    private String marque;
    private String modele;
    private int    annee;

    public Vehicule(String marque, String modele, int annee) {
        this.marque = marque;
        this.modele = modele;
        this.annee  = annee;
    }

    // Getters (accès contrôlé)
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public int    getAnnee()  { return annee;  }

    // Question 5 : méthode concrète dans la classe abstraite
    public void demarrer() {
        System.out.println("Le véhicule démarre.");
    }

    // Méthode abstraite (Abstraction)
    public abstract void afficherDetails();
}

// ---------------------------------------------------------------
// 2. Classe Voiture – hérite de Vehicule (Héritage)
// ---------------------------------------------------------------
class Voiture extends Vehicule {
    private int nombreDePortes;   // Attribut spécifique

    public Voiture(String marque, String modele, int annee, int nombreDePortes) {
        super(marque, modele, annee);  // Appel constructeur parent
        this.nombreDePortes = nombreDePortes;
    }

    @Override  // Redéfinition (Polymorphisme)
    public void afficherDetails() {
        demarrer();  // Q5 : appel méthode concrète du parent
        System.out.println("Voiture: " + getMarque() + " " + getModele()
                + " (" + getAnnee() + "), Portes: " + nombreDePortes);
    }
}

// ---------------------------------------------------------------
// 3. Classe Camion – hérite de Vehicule (Héritage)
// ---------------------------------------------------------------
class Camion extends Vehicule {
    private double capaciteDeCharge;   // Attribut spécifique

    public Camion(String marque, String modele, int annee, double capaciteDeCharge) {
        super(marque, modele, annee);  // Appel constructeur parent
        this.capaciteDeCharge = capaciteDeCharge;
    }

    @Override  // Redéfinition (Polymorphisme)
    public void afficherDetails() {
        demarrer();  // Q5 : appel méthode concrète du parent
        System.out.println("Camion: " + getMarque() + " " + getModele()
                + " (" + getAnnee() + "), Capacité: " + capaciteDeCharge + " tonnes");
    }
}

// ---------------------------------------------------------------
// 4. Question 6 : Classe Moto – hérite de Vehicule
// ---------------------------------------------------------------
class Moto extends Vehicule {
    private String typeDeGuidon;   // Attribut spécifique à Moto

    public Moto(String marque, String modele, int annee, String typeDeGuidon) {
        super(marque, modele, annee);
        this.typeDeGuidon = typeDeGuidon;
    }

    @Override
    public void afficherDetails() {
        demarrer();
        System.out.println("Moto: " + getMarque() + " " + getModele()
                + " (" + getAnnee() + "), Guidon: " + typeDeGuidon);
    }
}

// ---------------------------------------------------------------
// 5. Classe principale
// ---------------------------------------------------------------
public class GestionTransport {
    public static void main(String[] args) {

        Vehicule maVoiture = new Voiture("Toyota", "Corolla", 2021, 4);
        Vehicule monCamion = new Camion("Volvo", "FMX", 2019, 12.5);
        Vehicule maMoto    = new Moto("Yamaha", "MT-07", 2022, "Guidon plat");

        System.out.println("=== Voiture ===");
        maVoiture.afficherDetails();

        System.out.println("\n=== Camion ===");
        monCamion.afficherDetails();

        System.out.println("\n=== Moto ===");
        maMoto.afficherDetails();
    }
}

// ============================================================
//  RÉPONSES THÉORIQUES
// ============================================================
//
// Q1 – ENCAPSULATION :
//   marque, modele, annee → private dans Vehicule.
//   On y accède uniquement via getMarque(), getModele(), getAnnee().
//   Idem pour nombreDePortes, capaciteDeCharge, typeDeGuidon dans
//   leurs classes respectives.
//
// Q2 – HÉRITAGE :
//   Voiture, Camion et Moto utilisent `extends Vehicule`.
//   Ils héritent de tous les attributs/méthodes non-privés de Vehicule
//   (getters, demarrer()) sans les redéfinir sauf afficherDetails().
//
// Q3 – POLYMORPHISME :
//   maVoiture et monCamion sont déclarés de type Vehicule mais
//   référencent des objets Voiture et Camion. L'appel
//   afficherDetails() se résout dynamiquement selon l'objet réel.
//
// Q4 – ABSTRACTION :
//   Vehicule est abstract car elle ne sait pas COMMENT afficher
//   les détails (chaque véhicule a ses propres attributs).
//   Elle force les sous-classes à implémenter afficherDetails().
//
// Q7 – MOTS-CLÉS :
//   Redéfinition      → @Override
//   Héritage          → extends
//   Constructeur parent → super(...)

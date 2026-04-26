// ============================================================
//  TP 01 – Exercice 1.3 : Gestion de Comptes Bancaires
//  ENSA-BM  |  Pr. BE.ELBAGHAZAOUI
// ============================================================

// ---------------------------------------------------------------
// 1. Classe de base CompteBancaire
// ---------------------------------------------------------------
class CompteBancaire {
    // Encapsulation : attributs protégés (accessibles aux sous-classes)
    protected String numeroCompte;
    protected double solde;

    public CompteBancaire(String numeroCompte, double soldeInitial) {
        this.numeroCompte = numeroCompte;
        this.solde        = soldeInitial;
    }

    // Déposer de l'argent
    public void deposer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant invalide pour le dépôt.");
            return;
        }
        solde += montant;
        System.out.println("Dépôt de " + montant + " € → Solde : " + solde + " €");
    }

    // Retirer de l'argent (avec vérification de solde)
    public void retirer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant invalide pour le retrait.");
            return;
        }
        if (montant > solde) {
            System.out.println("Fonds insuffisants. Solde actuel : " + solde + " €");
            return;
        }
        solde -= montant;
        System.out.println("Retrait de " + montant + " € → Solde : " + solde + " €");
    }

    // Afficher le solde
    public void afficherSolde() {
        System.out.println("Compte [" + numeroCompte + "] – Solde : " + solde + " €");
    }

    public double getSolde()        { return solde; }
    public String getNumeroCompte() { return numeroCompte; }
}

// ---------------------------------------------------------------
// 2. Classe CompteCourant – hérite de CompteBancaire
// ---------------------------------------------------------------
class CompteCourant extends CompteBancaire {
    private double decouvertAutorise;  // Plafond de découvert

    public CompteCourant(String numeroCompte, double soldeInitial, double decouvertAutorise) {
        super(numeroCompte, soldeInitial);
        this.decouvertAutorise = decouvertAutorise;
    }

    // Surcharge : retrait autorisé jusqu'au découvert
    @Override
    public void retirer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant invalide.");
            return;
        }
        if (montant > solde + decouvertAutorise) {
            System.out.println("Limite de découvert dépassée. Opération refusée.");
            return;
        }
        solde -= montant;
        System.out.println("Retrait (CC) de " + montant + " € → Solde : " + solde + " €");
    }

    @Override
    public void afficherSolde() {
        System.out.println("Compte Courant [" + numeroCompte + "] – Solde : " + solde
                + " € (découvert autorisé : " + decouvertAutorise + " €)");
    }
}

// ---------------------------------------------------------------
// 3. Classe CompteEpargne – hérite de CompteBancaire
// ---------------------------------------------------------------
class CompteEpargne extends CompteBancaire {

    public CompteEpargne(String numeroCompte, double soldeInitial) {
        super(numeroCompte, soldeInitial);
    }

    // Calcul et ajout des intérêts au solde
    public void calculerInterets(double taux) {
        if (taux < 0) {
            System.out.println("Taux invalide.");
            return;
        }
        double interets = solde * (taux / 100);
        solde += interets;
        System.out.printf("Intérêts appliqués (%.2f%%) : +%.2f € → Solde : %.2f €%n",
                taux, interets, solde);
    }

    @Override
    public void afficherSolde() {
        System.out.println("Compte Épargne [" + numeroCompte + "] – Solde : " + solde + " €");
    }
}

// ---------------------------------------------------------------
// 4. Classe principale Banque
// ---------------------------------------------------------------
public class Banque {
    public static void main(String[] args) {

        System.out.println("========== COMPTE COURANT ==========");
        CompteCourant cc = new CompteCourant("CC-001", 1000.0, 500.0);
        cc.afficherSolde();
        cc.deposer(200.0);
        cc.retirer(300.0);
        cc.retirer(1500.0);  // Dépasse découvert → refusé
        cc.afficherSolde();

        System.out.println("\n========== COMPTE ÉPARGNE ==========");
        CompteEpargne ce = new CompteEpargne("CE-002", 5000.0);
        ce.afficherSolde();
        ce.deposer(1000.0);
        ce.calculerInterets(3.5);   // 3.5 % d'intérêts
        ce.retirer(200.0);
        ce.afficherSolde();
    }
}

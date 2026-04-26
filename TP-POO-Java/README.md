# TP 01 – Programmation Orientée Objet en Java
**ENSA-BM | Pr. BE.ELBAGHAZAOUI – Génie Logiciel**

---

## Structure du projet

```
TP-POO-Java/
├── exercice1_zoo/
│   └── Zoo.java              ← Exercice 1.1 : Zoo (Animal, Mammifere, Oiseau)
├── exercice2_vehicules/
│   └── GestionTransport.java ← Exercice 1.2 : Véhicules (Voiture, Camion, Moto)
├── exercice3_banque/
│   └── Banque.java           ← Exercice 1.3 : Comptes bancaires
└── README.md
```

---

## Exercice 1.1 – Zoo 

Concepts illustrés : **Encapsulation, Héritage, Abstraction, Polymorphisme**

### Compilation & exécution
```bash
cd exercice1_zoo
javac Zoo.java
java Zoo
```

### Sortie attendue
```
Tigre grogne.
Perroquet chante.
L'oiseau vole.
```

### Concepts POO couverts
| Concept | Implémentation |
|---|---|
| Encapsulation | `private String nom` + getter `getNom()` |
| Héritage | `Mammifere extends Animal`, `Oiseau extends Animal` |
| Abstraction | `abstract class Animal`, `abstract void faireDuBruit()` |
| Polymorphisme | Référence `Animal` → comportement selon l'objet réel |

---

## Exercice 1.2 – Gestion de Véhicules 🚗🚛🏍️

Concepts illustrés : **Abstraction, Héritage multiple, Polymorphisme, Extension**

### Compilation & exécution
```bash
cd exercice2_vehicules
javac GestionTransport.java
java GestionTransport
```

### Sortie attendue
```
=== Voiture ===
Le véhicule démarre.
Voiture: Toyota Corolla (2021), Portes: 4

=== Camion ===
Le véhicule démarre.
Camion: Volvo FMX (2019), Capacité: 12.5 tonnes

=== Moto ===
Le véhicule démarre.
Moto: Yamaha MT-07 (2022), Guidon: Guidon plat
```

### Mots-clés Java utilisés
| Rôle | Mot-clé |
|---|---|
| Héritage | `extends` |
| Redéfinition | `@Override` |
| Constructeur parent | `super(...)` |
| Abstraction | `abstract` |

---

## Exercice 1.3 – Gestion Bancaire 🏦

Concepts illustrés : **Encapsulation, Héritage, Polymorphisme, Surcharge de méthode**

### Compilation & exécution
```bash
cd exercice3_banque
javac Banque.java
java Banque
```

### Sortie attendue
```
========== COMPTE COURANT ==========
Compte Courant [CC-001] – Solde : 1000.0 € (découvert autorisé : 500.0 €)
Dépôt de 200.0 € → Solde : 1200.0 €
Retrait (CC) de 300.0 € → Solde : 900.0 €
Limite de découvert dépassée. Opération refusée.
Compte Courant [CC-001] – Solde : 900.0 € (découvert autorisé : 500.0 €)

========== COMPTE ÉPARGNE ==========
Compte Épargne [CE-002] – Solde : 5000.0 €
Dépôt de 1000.0 € → Solde : 6000.0 €
Intérêts appliqués (3,50%) : +210,00 € → Solde : 6210,00 €
Retrait de 200.0 € → Solde : 6010.0 €
Compte Épargne [CE-002] – Solde : 6010.0 €
```

### Hiérarchie des classes
```
CompteBancaire  (classe de base)
├── CompteCourant  (avec découvert autorisé)
└── CompteEpargne  (avec calcul d'intérêts)
```

---

## Prérequis

- Java JDK 8 ou supérieur
- Compiler avec `javac NomFichier.java`
- Exécuter avec `java NomClasse`

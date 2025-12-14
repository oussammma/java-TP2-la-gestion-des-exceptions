package org.example;

import java.util.ArrayList;

public class Main {
    private static ArrayList<CompteBancaire> comptes = new ArrayList<>();
    public static void main(String[] args) {
        System.out.println("===== TEST EXERCICE 1 =====\n");
        testExercice1();

        System.out.println("\n\n===== TEST EXERCICE 2 =====\n");
        testExercice2();
    }
    private static void testExercice1() {
        // Test 1 : Création valide
        try {
            EntierNaturel en1 = new EntierNaturel(5);
            System.out.println("Création réussie : " + en1);
            System.out.println("Valeur : " + en1.getVal());
        } catch (NombreNegatifException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Valeur erronée : " + e.getValeurErronee());
        }

        // Test 2 : Création avec valeur négative
        try {
            EntierNaturel en2 = new EntierNaturel(-3);
        } catch (NombreNegatifException e) {
            System.out.println("\nErreur capturée : " + e.getMessage());
            System.out.println("Valeur erronée : " + e.getValeurErronee());
        }

        // Test 3 : Modification valide et décrémentation
        try {
            EntierNaturel en3 = new EntierNaturel(3);
            System.out.println("\nEntier créé : " + en3);
            en3.decrementer();
            System.out.println("Après décrémentation : " + en3);
            en3.setVal(10);
            System.out.println("Après setVal(10) : " + en3);
        } catch (NombreNegatifException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // Test 4 : Décrémentation causant une valeur négative
        try {
            EntierNaturel en4 = new EntierNaturel(0);
            System.out.println("\nEntier créé : " + en4);
            en4.decrementer(); // Devrait lever une exception
        } catch (NombreNegatifException e) {
            System.out.println("Erreur capturée : " + e.getMessage());
            System.out.println("Valeur erronée : " + e.getValeurErronee());
        }
    }

    private static void testExercice2() {
        // Ajout de comptes
        System.out.println("=== AJOUT DE COMPTES ===");
        CompteCourant cc1 = new CompteCourant("CC001", 1000, "Alice Dupont", 500);
        CompteCourant cc2 = new CompteCourant("CC002", 1500, "Bob Martin", 300);
        CompteEpargne ce1 = new CompteEpargne("CE001", 5000, "Charlie Durand", 2.5);

        comptes.add(cc1);
        comptes.add(cc2);
        comptes.add(ce1);
        System.out.println("3 comptes ajoutés\n");

        // Affichage des comptes
        System.out.println("=== AFFICHAGE DES COMPTES ===");
        for (CompteBancaire compte : comptes) {
            compte.afficherSolde();
        }

        // Test des opérations
        System.out.println("\n=== OPÉRATIONS BANCAIRES ===");

        // Dépôt
        System.out.println("\n-- Dépôt --");
        cc1.depot(200);

        // Retrait valide
        System.out.println("\n-- Retrait valide --");
        try {
            cc1.retrait(300);
        } catch (FondsInsuffisantsException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // Retrait avec fonds insuffisants (compte épargne)
        System.out.println("\n-- Retrait avec fonds insuffisants --");
        try {
            ce1.retrait(6000);
        } catch (FondsInsuffisantsException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // Retrait avec découvert autorisé
        System.out.println("\n-- Retrait avec découvert autorisé --");
        try {
            cc1.retrait(1200); // Solde actuel ~900, découvert 500
        } catch (FondsInsuffisantsException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // Transfert valide
        System.out.println("\n-- Transfert valide --");
        try {
            cc2.transfert(ce1, 500);
        } catch (FondsInsuffisantsException | CompteInexistantException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // Transfert avec fonds insuffisants
        System.out.println("\n-- Transfert avec fonds insuffisants --");
        try {
            cc2.transfert(ce1, 2000);
        } catch (FondsInsuffisantsException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (CompteInexistantException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // Transfert vers compte inexistant
        System.out.println("\n-- Transfert vers compte inexistant --");
        try {
            cc1.transfert(null, 100);
        } catch (FondsInsuffisantsException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (CompteInexistantException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Compte inexistant : " + e.getNumeroCompte());
        }

        // Calcul des intérêts
        System.out.println("\n-- Calcul des intérêts (CompteEpargne) --");
        if (ce1 instanceof CompteEpargne) {
            ((CompteEpargne) ce1).calculerInterets();
        }

        // Suppression d'un compte
        System.out.println("\n=== SUPPRESSION D'UN COMPTE ===");
        comptes.remove(cc2);
        System.out.println("Compte " + cc2.getNumeroCompte() + " supprimé");

        // Affichage final
        System.out.println("\n=== ÉTAT FINAL DES COMPTES ===");
        for (CompteBancaire compte : comptes) {
            compte.afficherSolde();
        }
    }

    // Méthode utilitaire pour rechercher un compte
    private static CompteBancaire rechercherCompte(String numeroCompte)
            throws CompteInexistantException {
        for (CompteBancaire compte : comptes) {
            if (compte.getNumeroCompte().equals(numeroCompte)) {
                return compte;
            }
        }
        throw new CompteInexistantException(numeroCompte);
    }
}
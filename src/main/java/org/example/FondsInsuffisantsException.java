package org.example;

public class FondsInsuffisantsException extends Exception {
    private double montantDemande;
    private double soldeActuel;

    public FondsInsuffisantsException(double montantDemande, double soldeActuel) {
        super("Fonds insuffisants : demandé " + montantDemande + ", disponible " + soldeActuel);
        this.montantDemande = montantDemande;
        this.soldeActuel = soldeActuel;
    }

    public double getMontantDemande() {
        return montantDemande;
    }

    public double getSoldeActuel() {
        return soldeActuel;
    }
}

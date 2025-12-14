package org.example;

public abstract class CompteBancaire {
    protected String numeroCompte;
    protected double solde;
    protected String nomTitulaire;

    public CompteBancaire(String numeroCompte, double soldeInitial, String nomTitulaire) {
        this.numeroCompte = numeroCompte;
        this.solde = soldeInitial;
        this.nomTitulaire = nomTitulaire;
    }

    public void depot(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Dépôt de " + montant + " € effectué. Nouveau solde : " + solde + " €");
        }
    }

    public abstract void retrait(double montant) throws FondsInsuffisantsException;

    public void afficherSolde() {
        System.out.println("Compte " + numeroCompte + " (" + nomTitulaire + ") - Solde : " + solde + " €");
    }

    public void transfert(CompteBancaire compteDestination, double montant)
            throws FondsInsuffisantsException, CompteInexistantException {
        if (compteDestination == null) {
            throw new CompteInexistantException("null");
        }
        this.retrait(montant);
        compteDestination.depot(montant);
        System.out.println("Transfert de " + montant + " € effectué vers le compte " +
                compteDestination.numeroCompte);
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public double getSolde() {
        return solde;
    }

    public String getNomTitulaire() {
        return nomTitulaire;
    }
}

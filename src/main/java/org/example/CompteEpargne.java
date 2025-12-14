package org.example;

public class CompteEpargne extends CompteBancaire{
    private double tauxInteret;

    public CompteEpargne(String numeroCompte, double soldeInitial, String nomTitulaire,
                         double tauxInteret) {
        super(numeroCompte, soldeInitial, nomTitulaire);
        this.tauxInteret = tauxInteret;
    }

    @Override
    public void retrait(double montant) throws FondsInsuffisantsException {
        if (montant > solde) {
            throw new FondsInsuffisantsException(montant, solde);
        }
        solde -= montant;
        System.out.println("Retrait de " + montant + " € effectué. Nouveau solde : " + solde + " €");
    }

    public void calculerInterets() {
        double interets = solde * tauxInteret / 100;
        solde += interets;
        System.out.println("Intérêts calculés : " + interets + " € ajoutés au compte");
    }

    @Override
    public void afficherSolde() {
        super.afficherSolde();
        System.out.println("  (Taux d'intérêt : " + tauxInteret + "%)");
    }
}

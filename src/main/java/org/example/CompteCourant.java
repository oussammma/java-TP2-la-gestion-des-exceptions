package org.example;

public class CompteCourant extends CompteBancaire{
    private double decouvertAutorise;

    public CompteCourant(String numeroCompte, double soldeInitial, String nomTitulaire,
                         double decouvertAutorise) {
        super(numeroCompte, soldeInitial, nomTitulaire);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public void retrait(double montant) throws FondsInsuffisantsException {
        if (montant > solde + decouvertAutorise) {
            throw new FondsInsuffisantsException(montant, solde + decouvertAutorise);
        }
        solde -= montant;
        System.out.println("Retrait de " + montant + " € effectué. Nouveau solde : " + solde + " €");
    }

    @Override
    public void afficherSolde() {
        super.afficherSolde();
        System.out.println("  (Découvert autorisé : " + decouvertAutorise + " €)");
    }
}

package org.example;

public class CompteInexistantException extends Exception {
    private String numeroCompte;

    public CompteInexistantException(String numeroCompte) {
        super("Le compte " + numeroCompte + " n'existe pas");
        this.numeroCompte = numeroCompte;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }
}

package org.example;

public class ReferenceBancaire {
    int numeroClient;
    String nomTitulaire;
    String prenomTitulaire;
    String nomBanque;

    public ReferenceBancaire(int numeroClient, String nomTitulaire, String prenomTitulaire, String nomBanque) {
        this.numeroClient = numeroClient;
        this.nomTitulaire = nomTitulaire;
        this.prenomTitulaire = prenomTitulaire;
        this.nomBanque = nomBanque;
    }
}

package org.example;

public class Employe {
    protected String nom,prenom;
    protected int age,anciennete;
    protected ReferenceBancaire reference;
    public Employe(String nom, String prenom, int age, int anciennete,ReferenceBancaire reference )
    {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.anciennete = anciennete;
        this.reference = reference;
    }
    public double calculerBaseSalaire()
    {
        return 0;
    } // pour le polymorphisme
    public void afficher()
    {
    } // pour le polymorphisme

    public double calculerSalaire()
    {
        return 0;
    } // pour le polymorphisme

    void Afficher()
    {
        System.out.println("nom: "+ nom + "prenom "+ prenom + "age "+ age + "anncienete "+ anciennete + "ref" + " " + reference.nomBanque + " " + reference.nomTitulaire + " " + reference.prenomTitulaire + " " + reference.numeroClient );
    }
}

package org.example;

public class Employe {
    protected String nom,prenom;
    protected int age,anciennete;
    public Employe(String nom, String prenom, int age, int anciennete )
    {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.anciennete = anciennete;
    }
    public double calculerBaseSalaire()
    {
        return 0;
    } // pour le polymorphisme
    public double afficher()
    {
        return 0;
    } // pour le polymorphisme

    public double calculerSalaire()
    {
        return 0;
    } // pour le polymorphisme

    void Afficher()
    {
        System.out.println("nom: "+ nom + "prenom "+ prenom + "age "+ age + "anncienete "+ anciennete);
    }
}

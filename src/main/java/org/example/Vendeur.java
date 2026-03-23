package org.example;

public class Vendeur extends Commercial{

    public Vendeur(String nom, String prenom, int age, int anciennete, double chiffreAffaire, ReferenceBancaire ref )
    {
        super(nom,prenom,age,anciennete,chiffreAffaire,ref);
    }

    public void Afficher()
    {
        super.Afficher();
        System.out.println("Salaire Vendeur qui est un commerciale : " + super.calculerSalaire() );

    }
}

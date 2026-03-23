package org.example;

public class Representant extends Manutentionnaire{
    public Representant(String nom, String prenom, int age, int anciennete, double nbHeures, ReferenceBancaire ref )
    {
        super(nom,prenom,age,anciennete,nbHeures,ref);
    }


    public void Afficher()
    {
        super.Afficher();
        System.out.println("Salaire Representant qui est un Manutentionnaire: " + super.calculerSalaire() );

    }

}

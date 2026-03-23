package org.example;

public class Manutentionnaire extends Employe{
    private double nbHeures;
    final double baseSalaireHoraire = 200;

    public Manutentionnaire(String nom, String prenom, int age, int anciennete, double nbHeures )
    {
        super(nom,prenom,age,anciennete);
        this.nbHeures = nbHeures;
    }
    public double calculerBaseSalaire()
    {
        return baseSalaireHoraire * nbHeures;
    }

    public double calculerSalaire()
    {
        return  calculerBaseSalaire() + 0.1*anciennete * calculerBaseSalaire();
    }

    public void Afficher()
    {
        super.Afficher();
        System.out.println("Salaire Manutentionnaire: " + calculerSalaire() );

    }
}

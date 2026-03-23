package org.example;

public class technicien extends Employe{
    private int nbUsinesProduites;
    final double base = 5000, part = 3000, gain_unite = 10;

    public technicien(String nom, String prenom, int age, int anciennete, int nbUsinesProduites )
    {
        super(nom,prenom,age,anciennete);
        this.nbUsinesProduites = nbUsinesProduites;
    }
    public double calculerBaseSalaire()
    {
        return base+nbUsinesProduites * part * gain_unite;
    }

    public double calculerSalaire()
    {
        return  calculerBaseSalaire() + 0.1*anciennete * calculerBaseSalaire();
    }

    public void Afficher()
    {
        super.Afficher();
        System.out.println("Salaire technicien: " + calculerSalaire() );

    }
}

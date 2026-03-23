package org.example;

public class Commercial extends Employe{
    private double chiffreAffaire;
    final double base = 5000, part = 3000;

    public Commercial(String nom, String prenom, int age, int anciennete, double chiffreAffaire )
    {
        super(nom,prenom,age,anciennete);
        this.chiffreAffaire = chiffreAffaire;
    }
    public double calculerBaseSalaire()
    {
        return base+chiffreAffaire * part;
    }

    public double calculerSalaire()
    {
        return  calculerBaseSalaire() + 0.1*anciennete * calculerBaseSalaire();
    }

    public void Afficher()
    {
        super.Afficher();
        System.out.println("Salaire Commercial: " + calculerSalaire() );

    }
}

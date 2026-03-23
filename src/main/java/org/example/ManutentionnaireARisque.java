package org.example;

public class ManutentionnaireARisque extends Manutentionnaire {
    private final double prime = 100;
    public ManutentionnaireARisque(String nom, String prenom, int age, int anciennete, double nbHeures, ReferenceBancaire ref )
    {
        super(nom,prenom,age,anciennete,nbHeures,ref);
    }

    public double calculerSalaire()
    {
        return  super.calculerSalaire() + prime ;
    }
}

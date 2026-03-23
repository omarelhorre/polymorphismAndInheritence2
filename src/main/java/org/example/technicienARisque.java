package org.example;

public class technicienARisque extends technicien {
    private final double prime = 100;
    public technicienARisque(String nom, String prenom, int age, int anciennete, int nbUsinesProduites, ReferenceBancaire ref )
    {
        super(nom,prenom,age,anciennete,nbUsinesProduites,ref);
    }

    public double calculerSalaire()
    {
        return  super.calculerSalaire() + prime ;
    }


}

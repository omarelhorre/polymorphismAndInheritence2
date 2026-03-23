    package org.example;

    public class Representant extends Commercial{
        protected double nbHeures = 12;
        protected final double baseSalaireHoraire = 200;
        public Representant(String nom, String prenom, int age, int anciennete, double nbHeures, ReferenceBancaire ref )
        {
            super(nom,prenom,age,anciennete,nbHeures,ref);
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
            System.out.println("nom: "+ nom + "prenom "+ prenom + "age "+ age + "anncienete "+ anciennete + "ref" + " " + reference.nomBanque + " " + reference.nomTitulaire + " " + reference.prenomTitulaire + " " + reference.numeroClient );
            System.out.println("Salaire Representant: " + calculerSalaire());
        }

    }

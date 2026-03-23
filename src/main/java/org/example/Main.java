package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ReferenceBancaire ref = new ReferenceBancaire(1,"OMAR","EL HORRE", "ATTIJARI");

        Employe e = new Commercial("omar ","el horre ", 20, 2,3000,ref);
        Employe e2 = new technicien("kamal ","el horre ", 20, 2,3000,ref);
        Employe e3 = new Manutentionnaire("jamal ","el horre ", 20, 2,3000,ref);
        Employe e4 = new ManutentionnaireARisque("jamalAR ","el horre ", 20, 2,3000,ref);
        Employe e5 = new Representant("hamid ","el horre ", 20, 2,3000,ref);
        Employe e6 = new Vendeur("hamid ","el horre ", 20, 2,3000,ref);
        e.Afficher();
        e2.Afficher();
        e3.Afficher();
        e4.Afficher();
        e5.Afficher();
        e6.Afficher();
        Personnel p = new Personnel();
        p.embaucher(e);
        p.embaucher(e2);
        p.embaucher(e3);
        p.embaucher(e4);
        p.afficherSalaires();
        System.out.println("apres licence");
        p.licencier(e);
        p.afficherSalaires();
        p.licencierTous();
        System.out.println("apres licence");
        p.afficherSalaires();
    }
}

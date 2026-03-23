package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Employe e = new Commercial("omar ","el horre ", 20, 2,3000);
        Employe e2 = new technicien("kamal ","el horre ", 20, 2,3000);
        Employe e3 = new Manutentionnaire("jamal ","el horre ", 20, 2,3000);
        e.Afficher();
        e2.Afficher();
        e3.Afficher();
    }
}

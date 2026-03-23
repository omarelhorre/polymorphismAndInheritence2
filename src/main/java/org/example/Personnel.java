package org.example;
import java.util.ArrayList;
public class Personnel {
    ArrayList<Employe> employes = new ArrayList<Employe>();
    public void embaucher(Employe e)
    {
        employes.add(e);
    }
    public void licencier(Employe e)
    {
        employes.remove(e);
    }

    public void licencierTous()
    {
        employes.clear();
    }

    public void afficherSalaires()
    {
        for(Employe i : employes)
        {
            System.out.println(i.calculerSalaire());
        }
    }

    public double salaireMoyen()
    {
        double sum = 0;
        for(Employe i : employes)
        {
            sum = i.calculerSalaire() + sum;

        }
        return sum/employes.size();
    }

}


import IGestion.IGestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SocieteArrayList implements IGestion<Employe> {

    private ArrayList<Employe> listeEmployes = new ArrayList<>();

    // 🔹 Ajouter un employé
    @Override
    public void ajouterEmploye(Employe e) {
        listeEmployes.add(e);
    }

    // 🔹 Rechercher un employé par nom
    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : listeEmployes) {
            if (e.getNom().equalsIgnoreCase(nom))
                return true;
        }
        return false;
    }

    // 🔹 Rechercher un employé par objet
    @Override
    public boolean rechercherEmploye(Employe e) {
        return listeEmployes.contains(e);
    }

    // 🔹 Supprimer un employé
    @Override
    public void supprimerEmploye(Employe e) {
        if (listeEmployes.remove(e))
            System.out.println("Employé supprimé avec succès : " + e.getNom());
        else
            System.out.println("Employé introuvable !");
    }

    // 🔹 Afficher la liste des employés
    @Override
    public void displayEmploye() {
        for (Employe e : listeEmployes) {
            System.out.println(e);
        }
    }

    // 🔹 Trier les employés par id (Comparable)
    @Override
    public void trierEmployeParId() {
        Collections.sort(listeEmployes);
        System.out.println("Liste triée par ID !");
    }

    // 🔹 Trier par nom de département puis grade (Comparator)
    @Override
    public void trierEmployeParNomDépartementEtGrade() {
        Collections.sort(listeEmployes, new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {
                int cmpDept = e1.getNomDepartement().compareToIgnoreCase(e2.getNomDepartement());
                if (cmpDept == 0)
                    return Integer.compare(e1.getGrade(), e2.getGrade());
                return cmpDept;
            }
        });
        System.out.println("Liste triée par département puis grade !");
    }
}

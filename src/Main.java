
public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(1, "Ben Ali", "Ahmed", "IT", 3);
        Employe e2 = new Employe(2, "Trabelsi", "Sami", "Finance", 2);
        Employe e3 = new Employe(3, "Ben Ali", "Mouna", "IT", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("\n--- Liste initiale ---");
        societe.displayEmploye();

        System.out.println("\nRecherche par nom (Ben Ali) : " + societe.rechercherEmploye("Ben Ali"));
        System.out.println("Recherche par objet (e2) : " + societe.rechercherEmploye(e2));

        System.out.println("\n--- Tri par ID ---");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n--- Tri par Département puis Grade ---");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        System.out.println("\n--- Suppression d’un employé ---");
        societe.supprimerEmploye(e2);
        societe.displayEmploye();
    }
}

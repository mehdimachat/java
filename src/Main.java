import java.util.List;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        // Ajout d'employés
        societe.ajouterEmployee(new Employe(3, "Ben Ali", "Sofien", "Informatique", 2));
        societe.ajouterEmployee(new Employe(1, "Karray", "Amira", "Comptabilité", 1));
        societe.ajouterEmployee(new Employe(2, "Gharbi", "Mohamed", "Informatique", 3));
        societe.ajouterEmployee(new Employe(4, "Saidi", "Nour", "Informatique", 2));

        System.out.println("\n--- Liste initiale ---");
        societe.displayEmployee();

        // Recherche par nom
        System.out.println("\n--- Recherche 'Gharbi' ---");
        System.out.println(societe.rechercherEmployee("Gharbi"));

        // Suppression
        System.out.println("\n--- Suppression de Mohamed Gharbi ---");
        societe.supprimerEmployee(new Employe(2, "Gharbi", "Mohamed", "Informatique", 3));

        System.out.println("\n--- Après suppression ---");
        societe.displayEmployee();

        // Tri par ID
        System.out.println("\n--- Tri par ID ---");
        societe.trierEmployeeParId();
        societe.displayEmployee();

        // Tri par département, grade, nom
        System.out.println("\n--- Tri par département, grade, nom ---");
        societe.trierEmployeeParNomDepartementEtGrade();
        societe.displayEmployee();

        // Recherche avancée par département
        System.out.println("\n--- Recherche par département 'Informatique' ---");
        List<Employe> resultats = societe.rechercherParDepartement("Informatique");
        for (Employe e : resultats) {
            System.out.println(e);
        }
    }
}
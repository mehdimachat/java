import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {
    private ArrayList<Employe> employes;

    public SocieteArrayList() {
        employes = new ArrayList<>();
    }

    @Override
    public void ajouterEmployee(Employe e) {
        employes.add(e);
        System.out.println("Employé ajouté : " + e.getNom());
    }

    @Override
    public boolean rechercherEmployee(String nom) {
        for (Employe e : employes) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmployee(Employe e) {
        return employes.contains(e);
    }

    @Override
    public void supprimerEmployee(Employe e) {
        if (employes.remove(e)) {
            System.out.println("Employé supprimé : " + e.getNom());
        } else {
            System.out.println("Employé non trouvé.");
        }
    }

    @Override
    public void displayEmployee() {
        if (employes.isEmpty()) {
            System.out.println("Aucun employé.");
        } else {
            for (Employe e : employes) {
                System.out.println(e);
            }
        }
    }

    // Tri naturel (par id)
    @Override
    public void trierEmployeeParId() {
        Collections.sort(employes);
        System.out.println("Tri par ID effectué.");
    }

    // Tri personnalisé : département, puis grade, puis nom
    @Override
    public void trierEmployeeParNomDepartementEtGrade() {
        Collections.sort(employes, new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {
                int deptComp = e1.getNomDepartement().compareTo(e2.getNomDepartement());
                if (deptComp != 0) return deptComp;
                int gradeComp = Integer.compare(e1.getGrade(), e2.getGrade());
                if (gradeComp != 0) return gradeComp;
                return e1.getNom().compareTo(e2.getNom());
            }
        });
        System.out.println("Tri par département, grade, nom effectué.");
    }

    // Recherche avancée par département
    @Override
    public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> resultats = new ArrayList<>();
        for (Employe e : employes) {
            if (e.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                resultats.add(e);
            }
        }
        return resultats;
    }
}
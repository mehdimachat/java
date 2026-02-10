import java.util.Arrays;

public class Zoo {

    private static final int MAX_CAGES = 25; // Constante pour le nombre max de cages (Instruction 14)
    private Animal[] animals; // Tableau d'animaux
    private int animalCount; // Compteur d'animaux

    // Constructeur (Instruction 14 modifiée)
    public Zoo() {
        this.animals = new Animal[MAX_CAGES];
        this.animalCount = 0;
    }

    // Instruction 10 : Ajouter un animal
    public boolean addAnimal(Animal animal) {
        // Vérifier si le zoo est plein
        if (animalCount >= MAX_CAGES) {
            return false;
        }

        // Vérifier l'unicité (Instruction 12)
        if (findAnimal(animal.getName()) != -1) {
            return false; // Animal déjà présent
        }

        // Ajouter l'animal
        animals[animalCount] = animal;
        animalCount++;
        return true;
    }

    // Instruction 11.1 : Afficher tous les animaux
    public void displayAnimals() {
        if (animalCount == 0) {
            System.out.println("Le zoo est vide.");
            return;
        }
        System.out.println("Animaux dans le zoo :");
        for (int i = 0; i < animalCount; i++) {
            System.out.println("- " + animals[i].toString());
        }
    }

    // Instruction 11.2 : Rechercher un animal par nom
    public int findAnimal(String name) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    // Instruction 13 : Supprimer un animal
    public boolean removeAnimal(String name) {
        int index = findAnimal(name);
        if (index == -1) {
            return false; // Animal non trouvé
        }

        // Décalage des éléments pour réorganiser le tableau
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[animalCount - 1] = null; // Supprimer la référence
        animalCount--;
        return true;
    }

    // Instruction 15.1 : Vérifier si le zoo est plein
    public boolean isFull() {
        return animalCount >= MAX_CAGES;
    }

    // Instruction 15.2 : Comparer deux zoos et retourner celui avec le plus d'animaux
    public static Zoo compareZoos(Zoo zoo1, Zoo zoo2) {
        if (zoo1.animalCount >= zoo2.animalCount) {
            return zoo1;
        } else {
            return zoo2;
        }
    }

    // Getters (utiles pour les tests)
    public int getAnimalCount() {
        return animalCount;
    }
}
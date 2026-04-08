public class Main {
    public static void main(String[] args) {
        // Création d'un zoo avec une capacité de 3 cages
        Zoo zoo = new Zoo(3);

        // Test 1 : Animal valide
        System.out.println("=== Test 1 : Animal valide ===");
        try {
            zoo.addAnimal(new Animal("Lion", 5));
            System.out.println("Animal ajouté avec succès.");
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre d'animaux : " + zoo.getAnimalCount());
        System.out.println();

        // Test 2 : Animal avec âge négatif
        System.out.println("=== Test 2 : Âge négatif ===");
        try {
            zoo.addAnimal(new Animal("Tigre", -3));
            System.out.println("Animal ajouté avec succès.");
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre d'animaux : " + zoo.getAnimalCount());
        System.out.println();

        // Test 3 : Ajouts jusqu'à atteindre la capacité maximale
        System.out.println("=== Test 3 : Remplissage du zoo ===");
        try {
            zoo.addAnimal(new Animal("Girafe", 7));
            System.out.println("Animal ajouté avec succès.");
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre d'animaux : " + zoo.getAnimalCount());

        try {
            zoo.addAnimal(new Animal("Zèbre", 4));
            System.out.println("Animal ajouté avec succès.");
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre d'animaux : " + zoo.getAnimalCount());

        try {
            zoo.addAnimal(new Animal("Panda", 2));
            System.out.println("Animal ajouté avec succès.");
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre d'animaux : " + zoo.getAnimalCount());

        // Tentative de dépassement
        System.out.println("\n=== Test 4 : Dépassement de capacité ===");
        try {
            zoo.addAnimal(new Animal("Éléphant", 10));
            System.out.println("Animal ajouté avec succès.");
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre d'animaux : " + zoo.getAnimalCount());
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("=== PROSIT 2 - Gestion de Zoo ===\n");

        // === Instruction 5 : Création des classes ===
        System.out.println("--- Instruction 5 : Création des classes ---");

        // Création d'un animal sans constructeur (méthode longue)
        Animal lion = new Animal();
        lion.setFamily("Félidés");
        lion.setName("Simba");
        lion.setAge(5);
        lion.setMammal(true);

        // Création d'un zoo sans constructeur
        Zoo myZoo = new Zoo("Safari Park", "Tunis", 50);
        myZoo.setName("Zoo de Tunis");
        myZoo.setCity("Tunis");
        myZoo.setNbrCages(20);

        System.out.println("Animal créé: " + lion.getName());
        System.out.println("Zoo créé: " + myZoo.getName());

        // === Instruction 6 : Constructeurs paramétrés ===
        System.out.println("\n--- Instruction 6 : Constructeurs paramétrés ---");

        // Création d'animaux avec constructeur paramétré (plus simple!)
        Animal elephant = new Animal("Éléphantidés", "Dumbo", 10, true);
        Animal crocodile = new Animal("Crocodilidés", "Croc", 7, false);

        // Création d'un zoo avec constructeur paramétré
        Zoo anotherZoo = new Zoo("Wild Life", "Sousse", 30);

        System.out.println("Remarque: La création d'objets est maintenant en une seule ligne!");
        System.out.println("Code plus propre et plus lisible.");

        // === Instruction 7 : Création d'objets via les constructeurs ===
        System.out.println("\n--- Instruction 7 : Création d'objets via les constructeurs ---");

        // Création de plusieurs animaux avec les constructeurs
        Animal giraffe = new Animal("Giraffidés", "Gigi", 8, true);
        Animal penguin = new Animal("Sphéniscidés", "Pingu", 3, true);
        Animal snake = new Animal("Vipéridés", "Sly", 4, false);

        // Ajout des animaux au zoo
        myZoo.addAnimal(lion);
        myZoo.addAnimal(elephant);
        myZoo.addAnimal(crocodile);
        myZoo.addAnimal(giraffe);
        myZoo.addAnimal(penguin);
        myZoo.addAnimal(snake);

        // === Instruction 8 : Méthode displayZoo() ===
        System.out.println("\n--- Instruction 8 : Méthode displayZoo() ---");

        System.out.println("\nAffichage avec displayZoo():");
        myZoo.displayZoo();

        System.out.println("\nAffichage direct avec System.out.println(myZoo):");
        System.out.println(myZoo);

        System.out.println("\nAffichage avec System.out.println(myZoo.toString()):");
        System.out.println(myZoo.toString());

        System.out.println("\nRemarque: Les deux affichages montrent la même chose,");
        System.out.println("mais l'affichage est peu informatif (nom de la classe + hashcode).");

        // === Instruction 9 : La méthode toString() ===
        System.out.println("\n--- Instruction 9 : La méthode toString() ---");

        System.out.println("\nAffichage des animaux avec toString() redéfini:");
        System.out.println("Lion: " + lion);
        System.out.println("Éléphant: " + elephant);
        System.out.println("Crocodile: " + crocodile);

        System.out.println("\nAffichage du zoo avec toString() redéfini:");
        System.out.println(myZoo);

        System.out.println("\n=== FIN DU PROGRAMME ===");
    }
}
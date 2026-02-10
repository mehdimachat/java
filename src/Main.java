public class Main {
    public static void main(String[] args) {

        // Création d'un zoo
        Zoo myZoo = new Zoo();

        // Instruction 10 : Ajouter plusieurs animaux
        System.out.println("Ajout Lion : " + myZoo.addAnimal(new Animal("Lion", "Félin")));
        System.out.println("Ajout Tigre : " + myZoo.addAnimal(new Animal("Tigre", "Félin")));
        System.out.println("Ajout Éléphant : " + myZoo.addAnimal(new Animal("Éléphant", "Pachyderme")));

        // Instruction 11.1 : Afficher les animaux
        myZoo.displayAnimals();

        // Instruction 11.2 : Rechercher un animal
        System.out.println("Recherche 'Lion' : index = " + myZoo.findAnimal("Lion"));
        System.out.println("Recherche 'Girafe' : index = " + myZoo.findAnimal("Girafe"));

        // Instruction 12 : Test unicité
        System.out.println("Ajout Lion (doublon) : " + myZoo.addAnimal(new Animal("Lion", "Félin")));

        // Instruction 13 : Supprimer un animal
        System.out.println("Suppression 'Tigre' : " + myZoo.removeAnimal("Tigre"));
        myZoo.displayAnimals();

        // Instruction 14/15.1 : Tester si le zoo est plein
        System.out.println("Zoo plein ? " + myZoo.isFull());

        // Remplir le zoo jusqu'à la limite
        for (int i = 0; i < 25; i++) {
            myZoo.addAnimal(new Animal("Animal" + i, "Test"));
        }
        System.out.println("Zoo plein après ajout massif ? " + myZoo.isFull());

        // Instruction 15.2 : Comparer deux zoos
        Zoo zoo2 = new Zoo();
        zoo2.addAnimal(new Animal("Ours", "Ursidé"));
        zoo2.addAnimal(new Animal("Loup", "Canidé"));

        Zoo biggerZoo = Zoo.compareZoos(myZoo, zoo2);
        System.out.println("Le zoo avec le plus d'animaux a : " + biggerZoo.getAnimalCount() + " animaux.");
    }
}
public class Zoo {
    private Animal[] cages;
    private int animalCount;
    private int capacity;

    public Zoo(int capacity) {
        this.capacity = capacity;
        this.cages = new Animal[capacity];
        this.animalCount = 0;
    }

    // Méthode addAnimal modifiée : void + lève des exceptions
    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {
        // Vérification de l'âge
        if (animal.getAge() < 0) {
            throw new InvalidAgeException();
        }

        // Vérification de la capacité
        if (animalCount >= capacity) {
            throw new ZooFullException();
        }

        // Ajout normal
        cages[animalCount] = animal;
        animalCount++;
    }

    public int getAnimalCount() {
        return animalCount;
    }
}
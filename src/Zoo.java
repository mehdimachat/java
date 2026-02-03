public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;

    // Constructeur paramétré
    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;
        this.animals = new Animal[25]; // Tableau maximum de 25 animaux
    }

    // Getters et Setters
    public Animal[] getAnimals() {
        return animals;
    }

    public void setAnimals(Animal[] animals) {
        this.animals = animals;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNbrCages() {
        return nbrCages;
    }

    public void setNbrCages(int nbrCages) {
        this.nbrCages = nbrCages;
    }

    // Méthode pour afficher les informations du zoo
    public void displayZoo() {
        System.out.println("Nom du zoo: " + name);
        System.out.println("Ville: " + city);
        System.out.println("Nombre de cages: " + nbrCages);
    }

    // Redéfinition de la méthode toString()
    @Override
    public String toString() {
        return "Zoo [Nom=" + name + ", Ville=" + city +
                ", Nombre de cages=" + nbrCages + "]";
    }

    // Méthode pour ajouter un animal au zoo
    public void addAnimal(Animal animal) {
        for (int i = 0; i < animals.length; i++) {
            if (animals[i] == null) {
                animals[i] = animal;
                System.out.println("Animal " + animal.getName() + " ajouté au zoo.");
                return;
            }
        }
        System.out.println("Le zoo est plein! Impossible d'ajouter plus d'animaux.");
    }
}
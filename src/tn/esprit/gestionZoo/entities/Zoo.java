package tn.esprit.gestionZoo.entities;

public class Zoo {
    private final int nbrCage1 = 25; // constant max cages
    private String name;
    private String city;
    private Animal[] animals;
    private int nbrAnimals = 0;

    // Constructeur vide
    public Zoo() {
        animals = new Animal[nbrCage1];
    }

    // Constructeur avec paramètres
    public Zoo(String name, String city) {
        setName(name);
        this.city = city;
        animals = new Animal[nbrCage1];
    }

    // Getter/Setter pour name avec contrôle
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Zoo name cannot be empty! Setting to 'Unknown Zoo'.");
            this.name = "Unknown Zoo";
        } else {
            this.name = name;
        }
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getNbrAnimals() { return nbrAnimals; }

    // 💡 Ajout d'un animal dans le zoo
    public boolean addAnimal(Animal animal) {
        if (nbrAnimals >= nbrCage1) {
            System.out.println("The zoo is full, cannot add more animals!");
            return false;
        }
        if (animal == null) {
            System.out.println("Cannot add null animal!");
            return false;
        }
        animals[nbrAnimals++] = animal;
        System.out.println(animal.getName() + " added to the zoo.");
        return true;
    }

    // 💡 Affichage de tous les animaux
    public void displayAnimals() {
        System.out.println("Animals in " + name + " (" + city + "):");
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println(" - " + animals[i]);
        }
    }

    @Override
    public String toString() {
        return "Zoo{name='" + name + "', city='" + city + "', number of animals=" + nbrAnimals + "}";
    }
}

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
        setName(name); // passer par le setter
        this.city = city;
        animals = new Animal[nbrCage1];
    }

    // Getter/Setter pour name avec contrôle
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("tn.esprit.gestionzoo.entities.Zoo name cannot be empty! Setting to 'Unknown tn.esprit.gestionzoo.entities.Zoo'.");
            this.name = "Unknown tn.esprit.gestionzoo.entities.Zoo";
        } else {
            this.name = name;
        }
    }

    // Getters/Setters restants
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getNbrAnimals() { return nbrAnimals; }

    // Méthodes identiques à avant (addAnimal, removeAnimal, etc.)
    // ...
}

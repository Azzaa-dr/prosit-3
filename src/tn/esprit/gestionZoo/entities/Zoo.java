package tn.esprit.gestionZoo.entities;

public class Zoo {
    private final int nbrCage1 = 25;
    private String name;
    private String city;
    private Animal[] animals;
    private int nbrAnimals = 0;


    private Aquatic[] aquaticAnimals = new Aquatic[10];
    private int nbrAquatics = 0;

    public Zoo() {
        animals = new Animal[nbrCage1];
    }

    public Zoo(String name, String city) {
        setName(name);
        this.city = city;
        animals = new Animal[nbrCage1];
    }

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


    public void addAnimal(Animal animal) throws ZooFullException {
        if (nbrAnimals >= nbrCage1) {
            throw new ZooFullException("The zoo is full! Cannot add more animals.");
        }

        if (animal == null) {
            System.out.println("Cannot add null animal!");
            return;
        }

        animals[nbrAnimals++] = animal;
        System.out.println(animal.getName() + " added to the zoo.");
        System.out.println("Total animals: " + nbrAnimals);
    }



    public void addAquaticAnimal(Aquatic aquatic) {
        if (nbrAquatics < aquaticAnimals.length) {
            aquaticAnimals[nbrAquatics++] = aquatic;
            System.out.println(aquatic.getName() + " added to aquatic zone.");
        } else {
            System.out.println("Aquatic zone is full!");
        }
    }


    public void displayAquaticSwim() {
        System.out.println("\n=== Aquatic Animals Swimming ===");
        for (int i = 0; i < nbrAquatics; i++) {
            aquaticAnimals[i].swim();
        }
    }


    public float maxPenguinSwimmingDepth() {
        float maxDepth = 0;
        for (int i = 0; i < nbrAquatics; i++) {
            if (aquaticAnimals[i] instanceof Penguin p) {
                if (p.getSwimmingDepth() > maxDepth)
                    maxDepth = p.getSwimmingDepth();
            }
        }
        return maxDepth;
    }


    public void displayNumberOfAquaticsByType() {
        int nbrDolphins = 0, nbrPenguins = 0;
        for (int i = 0; i < nbrAquatics; i++) {
            if (aquaticAnimals[i] instanceof Dolphin)
                nbrDolphins++;
            else if (aquaticAnimals[i] instanceof Penguin)
                nbrPenguins++;
        }
        System.out.println("\nNumber of Dolphins: " + nbrDolphins);
        System.out.println("Number of Penguins: " + nbrPenguins);
    }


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

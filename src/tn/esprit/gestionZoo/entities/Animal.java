package tn.esprit.gestionZoo.entities;

public class Animal {
    private String name;
    private String family;
    private int age;
    private boolean isMammal;

    public Animal(String name, String family, int age, boolean isMammal) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Age cannot be negative for animal: " + name);
        }
        this.name = name;
        this.family = family;
        this.age = age;
        this.isMammal = isMammal;
    }

    public String getName() { return name; }

    @Override
    public String toString() {
        return name + " (" + family + ", " + age + " years)";
    }
}

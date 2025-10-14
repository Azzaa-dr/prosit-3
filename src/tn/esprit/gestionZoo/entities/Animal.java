package tn.esprit.gestionZoo.entities;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;
    static int nbrAnimals = 0;

    public Animal() {
        nbrAnimals++;
    }

    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        setAge(age);
        this.isMammal = isMammal;
        nbrAnimals++;
    }

    public String getFamily() { return family; }
    public void setFamily(String family) { this.family = family; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Age cannot be negative! Setting to 0.");
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public boolean isMammal() { return isMammal; }
    public void setMammal(boolean mammal) { isMammal = mammal; }

    @Override
    public String toString() {
        return "Animal{name='" + name + "', family='" + family + "', age=" + age +
                ", isMammal=" + isMammal + "}";
    }
}

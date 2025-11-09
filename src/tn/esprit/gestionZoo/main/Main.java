package tn.esprit.gestionZoo.main;

import tn.esprit.gestionZoo.entities.*;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("MyZoo", "Tunis");

        // Réduire le nombre de cages à 3 pour le test
        // (Tu peux modifier directement dans la classe Zoo : private final int nbrCage1 = 3;)

        Animal a1 = new Animal("Lion", "Africa", 5, true);
        Animal a2 = new Animal("Tiger", "India", 4, true);
        Animal a3 = new Animal("Monkey", "Congo", 3, false);
        Animal a4 = new Animal("Elephant", "Asia", 10, ²true);

        try {
            zoo.addAnimal(a1);
            zoo.addAnimal(a2);
            zoo.addAnimal(a3);
            zoo.addAnimal(a4);  // ⚠️ Ici, l’exception sera levée
        } catch (ZooFullException e) {
            System.out.println("❌ Exception caught: " + e.getMessage());
        }

        System.out.println("Number of animals in zoo: " + zoo.getNbrAnimals());
    }
    try {
        Animal a1 = new Animal("Penguin", "Bird", -2, false);
        zoo.addAnimal(a1);
    } catch (InvalidAgeException e) {
        System.out.println("❌ Invalid age: " + e.getMessage());
    } catch (ZooFullException e) {
        System.out.println("❌ Zoo full: " + e.getMessage());
    }

}

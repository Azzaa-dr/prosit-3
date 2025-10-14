package tn.esprit.gestionZoo.main;

import tn.esprit.gestionZoo.entities.*;

public class Main {
    public static void main(String[] args) {

        Dolphin dolphin1 = new Dolphin("Mammal", "Dolly", 8, true, "Sea", 25.5f);
        Penguin penguin1 = new Penguin("Bird", "Pingo", 4, false, "Antarctica", 20.3f);
        Penguin penguin2 = new Penguin("Bird", "Pinga", 5, false, "Antarctica", 32.1f);

        Zoo zoo = new Zoo("Belvédère", "Tunis");


        zoo.addAquaticAnimal(dolphin1);
        zoo.addAquaticAnimal(penguin1);
        zoo.addAquaticAnimal(penguin2);


        zoo.displayAquaticSwim();


        System.out.println("\nMax penguin depth: " + zoo.maxPenguinSwimmingDepth() + " m");


        zoo.displayNumberOfAquaticsByType();
    }
}

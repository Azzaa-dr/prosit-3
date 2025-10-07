package tn.esprit.gestionZoo.main;

import tn.esprit.gestionZoo.entities.Zoo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) ;
    Animal tiger = new Animal();
tiger.setName("Simba");
tiger.setFamily("Felidae");
tiger.setAge(9);
tiger.setMammal(true);

    Zoo zoo1 = new Zoo();
zoo1.setName("Belvédère");  // si vide => remplacé par "Unknown tn.esprit.gestionzoo.entities.Zoo"
zoo1.setCity("Tunis");

}
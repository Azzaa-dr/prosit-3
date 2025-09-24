class Main {
public static void main(String[] args) {
    Zoo zoo1 = new Zoo("Belvédère", "Tunis");
    Zoo zoo2 = new Zoo("Carthage", "Carthage");
    Animal tiger = new Animal();
    tiger.name="simba";
    tiger.family="Felidae";
    tiger.age=9;
    tiger.isMammal=true;
    Animal chat = new Animal();
    chat.name="besbes";
    chat.isMammal=true;
    chat.age=2;
    chat.family="Felidae.";
    Animal chien = new Animal();
    chien.name="layka";
    chien.isMammal=true;
    chien.age=2;
    chien.family="Canidae";
    Animal  giraffe= new Animal();
    giraffe.name="gigi";
    giraffe.isMammal=true;
    giraffe.age=4;
    giraffe.family="Giraffidae";
    zoo2.addAnimal(tiger);
    zoo2.addAnimal(chat);
    zoo2.addAnimal(chien);
    zoo2.addAnimal(giraffe);
    zoo2.displayZoo();
    zoo2.displayAnimals();

    int index = zoo2.searchAnimal(tiger);

    System.out.println("Index of " + tiger.name + " in zoo1: " + index);
    Animal rubbet= new Animal();
    rubbet.name="bunny";
    int idx2 = zoo1.searchAnimal(rubbet);
    System.out.println("Index of Rex in zoo1: " + idx2);

    boolean removed = zoo1.removeAnimal(chat);
    System.out.println("Removed " + chat.name + ": " + removed);
    zoo1.displayAnimals();

    Zoo biggerZoo = Zoo.comparerZoo(zoo1, zoo2);
    System.out.println("Zoo with more animals: " + biggerZoo.name);
}
}
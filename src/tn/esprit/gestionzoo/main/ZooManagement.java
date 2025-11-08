package tn.esprit.gestionzoo.main;
import tn.esprit.gestionzoo.entities.*;
import tn.esprit.gestionzoo.exception.InvalidAgeException;
import tn.esprit.gestionzoo.exception.ZooFullException;

public class ZooManagement {

    // Variables membres
    int nbrCages = 20;
    String zooName = "my zoo";

    // Méthode principale
    public static void main(String[] args) {
        // prosit1
        /*Scanner sc = new Scanner(System.in);

        package1.ZooManagement zoo = new package1.ZooManagement();

        System.out.print("Entrez le nom du zoo : ");
        zoo.zooName = sc.nextLine();

        System.out.print("Entrez le nombre de cages : ");
        zoo.nbrCages = sc.nextInt();

        System.out.println(zoo.zooName + " " + "comporte"+ " " + zoo.nbrCages + " cages.");*/


        //prosit2
        /*// ce objet ce faire avec constructeur paramétré
        package2.Animal lion = new package2.Animal("lion1", "lion", 5, true);

        System.out.println("animal family : " + lion.family + " lion nom :" + lion.name + " age :" + lion.age +" isMammal :" + lion.isMammal);

        // ce objet ce faire avec constructeur vide
        package2.Zoo myzoo= new package2.Zoo();
        myzoo.name="belvidére";
        myzoo.city="ariana" ;
        myzoo.nbrCages=20 ;
        System.out.println("nom de zoo : " + myzoo.name + " city:" + myzoo.city + " nombre de cages  :" + myzoo.nbrCages );

        myzoo.displayZoo();
        System.out.println(myzoo.toString());

        lion.displayAnimal();
        System.out.println(lion); */

        /*
        Zoo myZoo = new Zoo("My package2.Zoo", "Tunis", 3);

        Animal chat = new Animal("chat1", "michel", 5, true);
        Animal chien = new Animal("chien1", "prince", 4, true);
        Animal tigre= new Animal("tigre1", "tito", 6, true);



        System.out.println(myZoo.addAnimal(chat));
        System.out.println(myZoo.addAnimal(chien));
        System.out.println(myZoo.addAnimal(tigre));


        for (int i = 0; i < myZoo.getNbrAnimals(); i++) {
            System.out.println(myZoo.getAnimals()[i]);
        }

        myZoo.displayAnimals();

        int index = myZoo.searchAnimal(chat);
        System.out.println("Index de l’animal existant : " + index);

        Animal chat2 = new Animal("chat1", "michel", 5, true);
        int index2 = myZoo.searchAnimal(chat2);
        System.out.println("Index du nouvel animal : " + index2);

        myZoo.removeAnimal(tigre);

        myZoo.displayAnimals();

        if (myZoo.isZooFull()) {
            System.out.println("Le zoo est plein !");
        }
        else {
            System.out.println("Le zoo n'est pas plein.");
        }

        Zoo zoo1 = new Zoo("package2.Zoo 1", "Tunis",17);
        Zoo zoo2 = new Zoo("package2.Zoo 2", "Sfax",14);

        zoo1.addAnimal(new Animal("Felidae", "Simba", 5, true));
        zoo2.addAnimal(new Animal("Elephantidae", "Dumbo", 10, true));

        Zoo zooAvecPlusAnimaux = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("Le zoo avec le plus d'animaux est : "
                + zooAvecPlusAnimaux.getName() + " avec " + zooAvecPlusAnimaux.getNbrAnimals() + " animaux.");*/

        //prosit5
        /*
        Aquatic fish=new  Aquatic("mer",1,"fish1","family1",false);
        System.out.println(fish);
        fish.swim();

        Dolphin dolphin=new Dolphin("dolphin1","family1",2,true,3);
        System.out.println(dolphin);
        dolphin.swim();

        Penguin penguin = new Penguin("penguin1","family1",3,false,6);
        System.out.println(penguin);
        penguin.dive();

        Terrestre lion = new Terrestre("Simba","family1", 5, true, 4);
        Terrestre spider = new Terrestre("spider","family3", 2, false, 8);
        System.out.println(lion);
        System.out.println(spider);
*/

        //prosit 6
        /*Zoo zoo = new Zoo("zoo1", "ariana", 10);
        Dolphin dolphin = new Dolphin("dolphin1", "family1", 2, true, 3);
        Dolphin dolphin1 = new Dolphin("dolphin1", "family1", 2, true, 3);
        Dolphin dolphin2 = new Dolphin("dolphin2", "family1", 6, true, 7);

        Penguin penguin = new Penguin("penguin1", "family1", 3, false, 6);
        Penguin penguin1 = new Penguin("penguin2", "family1", 1, false, 4);

        zoo.addAquaticAnimal(dolphin);
        zoo.addAquaticAnimal(dolphin1);
        zoo.addAquaticAnimal(dolphin2);

        zoo.addAquaticAnimal(penguin);
        zoo.addAquaticAnimal(penguin1);

        zoo.displayAquaticSwim();

        float max = zoo.maxPenguinSwimmingDepth();
        System.out.println("Max Swimming Depth: " + max);

        zoo.displayNumberOfAquaticsByType();

        System.out.println(dolphin.equals(dolphin1));
        System.out.println(dolphin.equals(dolphin2));*/

        //prosit 7
        /*Zoo zoo = new Zoo("mon zoo","ariana", 3);
        Dolphin dolphin = new Dolphin("dolphin1", "family1", -2, true, 3);
        Penguin penguin = new Penguin("islem", "hadriche", 3, false, 6);
        Animal lion = new Animal("lion", "family1", 3, true);




        try{
            zoo.addAnimal(dolphin);
            System.out.println("Nombre d'animaux : " + zoo.getNbrAnimals());
            zoo.addAnimal(penguin);
            System.out.println("Nombre d'animaux : " + zoo.getNbrAnimals());
            zoo.addAnimal(lion);
            System.out.println("Nombre d'animaux : " + zoo.getNbrAnimals());

        } catch (ZooFullException ex){
            System.out.println("erreur :" + ex.getMessage());

        }
        catch (InvalidAgeException e) {
            System.out.println("erreur :" + e.getMessage());

        }*/



        //prosit8

        Dolphin dolphin = new Dolphin("dolphin1", "family1", 2, true, 3);
        System.out.println("test de dolphin");
        dolphin.eatMeat(Food.MEAT);

        Penguin penguin = new Penguin("penguin", "family1", 3, false, 6);
        System.out.println("test de penguin");
        penguin.eatMeat(Food.PLANT);

        Terrestre bear = new Terrestre("bear", "family1", 4, true, 2);
        System.out.println("test de bear");
        bear.eatMeat(Food.MEAT);
        bear.eatPlant(Food.PLANT);
        bear.eatPlantAndMeat(Food.BOTH);

    }






    }



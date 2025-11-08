package tn.esprit.gestionzoo.entities;
import tn.esprit.gestionzoo.exception.ZooFullException;
import tn.esprit.gestionzoo.exception.InvalidAgeException;



public class Zoo {
    private Animal[] animals ;
    private String name ;
    private String city ;
    public int nbrCages=25 ;

    private Aquatic[] aquaticAnimals = new Aquatic[10];




    // Constructeur vide
    private Zoo(){

    }
    // Constructeur paramétré
    public Zoo(String name, String city, int nbrCages ) {
        this.setName(name);
        this.setCity(city) ;
        this.animals = new Animal[nbrCages];
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(name == null || name.isEmpty()){ //if(name.equals="") ou isblack
            System.out.println("Nom du zoo vide !");
        } else {
            this.name = name;
        }
    }

    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public void displayZoo() {
        System.out.println("package2.Zoo : " + name + " de city " + city +  " contient " + nbrCages + " cages.");
    }

    @Override
    public String toString() {
        return "package2.Zoo : " + name + " situé à " + city + " contient " + nbrCages + " cages.";
    }


    private int nbrAnimals = 0;
    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {
        // Vérifier si le zoo est plein
        if (isZooFull()) {
            throw new ZooFullException("impossible d'ajouter un autre animal : zoo est plein");

        }

        if (animal.getAge() < 0){
            throw new InvalidAgeException("impossible d'ajouter " +animal.getAge() + " !!");
        }

        // Vérifier si l’animal existe déjà (par nom)
        for (int i = 0; i < nbrAnimals; i++) {
            if ( animals[i].getName().equals(animal.getName())) {
                System.out.println("impossible d'ajouter " + animal.getName() + " : animal déjà présent !");
            }
        }

        // Ajouter l’animal
        animals[nbrAnimals] = animal;
        nbrAnimals++;
        System.out.println(  " l'animal ajouté avec succès !");
    }

    public boolean removeAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) {

                for (int j = i; j < nbrAnimals - 1; j++) {
                    animals[j] = animals[j + 1];
                }
                animals[nbrAnimals - 1] = null;
                nbrAnimals--;
                System.out.println(animal.getName() + " supprimé avec succès !");
                return true;
            }
        }
        System.out.println(animal.getName() + " non trouvé dans le zoo !");
        return false; // animal non trouvé
    }

    public boolean isZooFull() {
        return nbrAnimals >= nbrCages;
    }


    public void displayAnimals() {
        System.out.println("Animaux dans le zoo " + getName() + " :");
        for (int i = 0; i < nbrAnimals; i++) {
            Animal a = animals[i];
            System.out.println("animal n "+ i + "=" +a.getName() + " (" + a.getFamily() + "), âge : " + a.getAge() + ", mammifère : " + a.isIsMammal());
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) { // comparaison par nom
                return i; // retourne l’indice
            }
        }
        return -1; // non trouvé
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.nbrAnimals >= z2.nbrAnimals) {
            return z1;
        } else {
            return z2;
        }
    }


    public int getNbrAnimals() {
        return nbrAnimals;
    }


    private int aquaticCount = 0;
    public void addAquaticAnimal(Aquatic aquatic){
        if (aquaticCount < aquaticAnimals.length){
            aquaticAnimals[aquaticCount] = aquatic;
            aquaticCount++;
        }
        else {
            System.out.println("Impossible d'ajouter une autre animale  zoo !");
        }
    }

    /*public void displayAquaticSwim() {
        for (int i=0 ; i<aquaticCount; i++){
            aquaticAnimals[i].swim();
        }
    }*/


    public float maxPenguinSwimmingDepth() {
        float maxDepth =0;
        for (int i=0 ; i<aquaticCount; i++){
            if (aquaticAnimals[i] instanceof Penguin){
                Penguin p = (Penguin)   aquaticAnimals[i];
                if (p.getSwimmingDepth() > maxDepth){
                    maxDepth = p.getSwimmingDepth();
                }
            }
        }
        return maxDepth;
    }


    public void displayNumberOfAquaticsByType() {
        int dolphinCount = 0;
        int penguinCount = 0;
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                penguinCount++;
            } else if (aquaticAnimals[i] instanceof Dolphin) {
                dolphinCount++;

            }
        }
        System.out.println("le nombre de dophin dans zoo :" + " " + dolphinCount + " " + "le nombre de peguin dans zoo :" + " " + penguinCount);
    }
    }





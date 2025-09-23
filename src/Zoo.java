public class Zoo {
    Animal [] animals ;
    String name ;
    String city ;
    static final int nbrCages=25 ;
    // Constructeur vide
    public Zoo(){

    }
    // Constructeur paramétré
    public Zoo(String name, String city, int nbrCages ) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[nbrCages];
    }

    public void displayZoo() {
        System.out.println("Zoo : " + name + " de city " + city +
                " contient " + nbrCages + " cages.");
    }

    @Override
    public String toString() {
        return "Zoo : " + name + " situé à " + city + " contient " + nbrCages + " cages.";
    }


    int nbrAnimals=0;
    public boolean addAnimal(Animal animal) {
        // Vérifier si le zoo est plein
        if (nbrAnimals >= nbrCages) {
            System.out.println("Impossible d'ajouter " + animal.name + " : zoo plein !");
            return false;
        }

        // Vérifier si l’animal existe déjà (par nom)
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].name.equals(animal.name)) {
                System.out.println("Impossible d'ajouter " + animal.name + " : animal déjà présent !");
                return false;
            }
        }

        // Ajouter l’animal
        animals[nbrAnimals] = animal;
        nbrAnimals++;
        System.out.println(animal.name + " ajouté avec succès !");
        return true;
    }

    public boolean removeAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].name.equals(animal.name)) {

                for (int j = i; j < nbrAnimals - 1; j++) {
                    animals[j] = animals[j + 1];
                }
                animals[nbrAnimals - 1] = null;
                nbrAnimals--;
                System.out.println(animal.name + " supprimé avec succès !");
                return true;
            }
        }
        System.out.println(animal.name + " non trouvé dans le zoo !");
        return false; // animal non trouvé
    }

    public boolean isZooFull() {
        return nbrAnimals >= nbrCages;
    }


    public void displayAnimals() {
        System.out.println("Animaux dans le zoo " + name + " :");
        for (int i = 0; i < nbrAnimals; i++) {
            Animal a = animals[i];
            System.out.println("animal n "+ i + "=" +a.name + " (" + a.family + "), âge : " + a.age + ", mammifère : " + a.isMammal);
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].name.equals(animal.name)) { // comparaison par nom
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
}

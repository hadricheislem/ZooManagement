package tn.esprit.gestionzoo.entities;

public class Aquatic extends Animal implements Carnivore<Food> {
    private String habitat;

    public String getHabitat() {

        return habitat;
    }

    public void setHabitat(String habitat) {

        this.habitat = habitat;
    }

    public Aquatic() {
    }

    public Aquatic(String habitat, int age, String name, String family, boolean isMammal) {
        super(family, name, age, isMammal);
        this.setHabitat (habitat);
    }

    //public abstract void swim();

    public String toString() {

        return super.toString() + " habitat: " + habitat;
    }

    /*@Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        else if (obj == null) {
            return false;
        }
        else {
            if (this instanceof)
        }
    }*/

    public void eatMeat(Food meat) {
        System.out.println("the animal eat meat");
    }
}


package tn.esprit.gestionzoo.entities;

public class Terrestre extends Animal implements Omnivore <Food> {
    private int nbrLegs ;

    public Terrestre(){
    }

    public Terrestre(String name,String family, int age, boolean isMammal, int nbrLegs){
        super(family,name,age,isMammal);
        this.nbrLegs = nbrLegs;
    }

    public int getNbrLegs() {
        return nbrLegs;
    }

    public void setNbrLegs(int nbrLegs) {
        this.nbrLegs = nbrLegs;
    }

    public String toString(){
        return super.toString()+";"+" "+"nombre de legs"+nbrLegs;
    }


    public void eatMeat(Food meat) {
        System.out.println("the animal eat meat");
    }
    public void eatPlant(Food plant) {
        System.out.println("the animal eat plant");
    }
    public void eatPlantAndMeat(Food food) {
        System.out.println("the animal eat plant, and meat");
    }

}

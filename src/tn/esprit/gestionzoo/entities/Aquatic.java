package tn.esprit.gestionzoo.entities;

public class Aquatic extends Animal{
    private String habitat ;

    public Aquatic(){
    }

    public Aquatic(String habitat , int age,String name,String family,boolean isMammal){
        super(family,name,age,isMammal);
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }
    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public void swim(){
        System.out.println("this aquatic animal is swimming");
    }

    public String toString(){
        return super.toString()+" habitat: "+habitat;
    }

}

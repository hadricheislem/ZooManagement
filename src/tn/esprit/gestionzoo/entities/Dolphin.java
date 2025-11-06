package tn.esprit.gestionzoo.entities;

public class Dolphin extends Aquatic {
    private float swimmingSpeed;

    public Dolphin(){
    }

    public Dolphin(String name,String family,int age , boolean isMammal,   float swimmingSpeed){
        this.swimmingSpeed = swimmingSpeed;
    }

    public float getSwimmingSpeed(){

        return swimmingSpeed;
    }

    public void setSwimmingSpeed(float swimmingSpeed){

        this.swimmingSpeed = swimmingSpeed;
    }

    public void swim(){

        System.out.println("this dolphin is swimming");
    }

    public String toString(){

        return super.toString()+";"+" "+"swimmingSpeed"+getSwimmingSpeed();
    }

}

package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatic {
    private float swimmingDepth;

    public Penguin(){
    }

    public Penguin(String name, String family , int age , boolean isMammal, float swimmingDepth){
        this.swimmingDepth = swimmingDepth;
    }

    public float getSwimmingDepth(){

        return swimmingDepth;
    }

    public void setSwimmingDepth(float swimmingDepth){

        this.swimmingDepth = swimmingDepth;
    }

    public void swim (){

        System.out.println("this penguin can dive up to"+ swimmingDepth + "meters under water");
    }

    public String toString(){

        return super.toString()+" ; "+" " +" swimmingDepth ="+" "+swimmingDepth;
    }

}

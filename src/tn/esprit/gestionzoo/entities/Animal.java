package tn.esprit.gestionzoo.entities;

public class Animal {
    private String family ;
    private String name ;
    private int age ;
    private boolean isMammal ;

    // Constructeur vide
    public Animal(){

    }
    // Constructeur paramétré
    public Animal(String family,String name, int age, boolean isMammal) {
        this.setFamily(family);
        this.setName(name);
        this.setAge(age);
        this.setIsMammal(isMammal);
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        if (name==null|| name.isEmpty()){
            System.out.println("Nom vide !");
        }
        else {
            this.name = name;
        }
    }

    public String getFamily(){
        return family;
    }
    public void setFamily(String family){
        if (family==null|| family.isEmpty()){
            System.out.println("Family vide !");
        }
        else{
            this.family= family;
        }

    }

    public int getAge(){
        return age;
    }
    public void setAge(int age){
        if (age<0){
            System.out.println("Age must be positive !");
        }
        else{
            this.age = age;
        }
    }


    public boolean isIsMammal(){
        return isMammal;
    }

   public void setIsMammal(boolean isMammal){
        this.isMammal = isMammal;
   }


    public void displayAnimal() {
        System.out.println("package2.Animal family: " + getFamily() + " animal name " + getName() + " animal age" + getAge() + " isMammal: " + isIsMammal());
    }

    @Override
    public String toString() {
        return "package2.Animal family: " + getFamily() + " animal name " + getName() + " animal age" + getAge() + " isMammal: " + isIsMammal();
    }

}


public class Animal {
    String family ;
    String name ;
    int age ;
    boolean isMammal ;

    // Constructeur vide
    public Animal(){

    }
    // Constructeur paramétré
    public Animal(String family,String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    public void displayAnimal() {
        System.out.println("Animal family: " + family + " animal name " + name + " animal age" + age + " isMammal: " + isMammal);
    }

    @Override
    public String toString() {
        return "Animal family: " + family + " animal name " + name + " animal age" + age + " isMammal: " + isMammal;
    }

}


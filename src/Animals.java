public class Animals {
    String family ;
	String name ;
	int age ;
	boolean isMammal ;

    public Animals(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    public String toString() {
        return "Animal: " + name + ", Famille: " + family + ", Âge: " + age + ", Mammifère: " + isMammal;
    }
}

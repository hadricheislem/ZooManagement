package tn.esprit.gestionzoo.entities;

public class Terrestre extends Animal{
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


}

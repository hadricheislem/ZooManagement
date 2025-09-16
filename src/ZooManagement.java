import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args) {
        /* int nbrCages=20 ;
        String zooName="my zoo";
        //System.out.println(zooName+" "+ "comporte" +" " +nbrCages + " " + "cages");
        Scanner input = new Scanner(System.in);
        do {
            System.out.print("Enter zoo name: ");
            zooName = input.nextLine();
            if (zooName.trim().isEmpty()) {
                System.out.println("Invalid zoo name");
            }
        } while (zooName.trim().isEmpty()) ;

        do {
            System.out.print("Enter number of zoo cages: ");
            if (input.hasNextInt()) {
                nbrCages = input.nextInt();
                if (nbrCages <= 0) {
                    System.out.println("number of cages must be > 0 !!");
                }
            } else {
                System.out.println("Invalid number of zoo cages");
                input.next();
            }
        }  while (nbrCages <= 0);


        System.out.println("zooName :"+" "+ zooName +" et" +" "+ "nbr de Cages:" + " " + nbrCages);

        System.out.println("NomDuZoo"+" "+" comporte" +" "+ "X" + " " + "cages"); */

        /*Animals lion= new Animals();
        lion.family = "1";
        lion.name = "lion";
        lion.age = 7 ;
        lion.isMammal = true;

        Zoo myZoo= new Zoo();
        myZoo.name = "myZoo";
        myZoo.city = "Tunis" ;
        myZoo.nbrCages = 25;
        myZoo.animals= new Animal[10];*/

        Animals lion = new Animals("1", "lion",7,true);

        Zoo myZoo = new Zoo("myZoo", "tunis", 25);


        System.out.println("Animal: " + lion.name + " Famille: " + lion.family + " Âge: " + lion.age + " Mammifère: " + lion.isMammal);
        System.out.println("Zoo: " + myZoo.name + " Ville: " + myZoo.city + " Nombre de cages: " + myZoo.nbrCages);

        myZoo.displayZoo();
        System.out.println(myZoo);


    }
}

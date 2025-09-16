import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args) {
        int nbrCages=20 ;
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

        System.out.println("NomDuZoo"+" "+" comporte" +" "+ "X" + " " + "cages");
    }
}

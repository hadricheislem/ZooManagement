package tn.esprit.gestionemployes.main;

import tn.esprit.gestionemployes.entities.Employe;
import tn.esprit.gestionemployes.entities.SocieteArrayList;
import tn.esprit.gestionemployes.entities.DepartementHashSet;
import tn.esprit.gestionemployes.entities.Departement;

public class main {
    public static void main(String[] args) {
        //prosit9
        /*SocieteArrayList s=new SocieteArrayList();

        Employe e1=new Employe(1,"islem","hadriche","cybersécutité",3);
        Employe e2=new Employe(2,"foulen1","benfoulen1","marketing",1);
        Employe e3=new Employe(3,"foulen2","benfoulen2","IT",3);
        Employe e4=new Employe(4,"foulen3","benfoulen3","finance",2);

        s.ajouterEmploye(e1);
        s.ajouterEmploye(e2);
        s.ajouterEmploye(e3);
        s.ajouterEmploye(e4);

        System.out.println("la liste des employes:");
        s.afficherEmploye();

        System.out.println("recherche de l'emplye :"+e1.getNom());
        s.rechercherEmploye(e1.getNom());

        System.out.println("suppression de l'emplye :"+e4.getNom());
        s.supprimerEmploye(e4);

        System.out.println("trie de l'employe");
        s.trierEmployeParId();
*/
        //prosit10
        DepartementHashSet service = new DepartementHashSet();


        Departement d1 = new Departement(1, "Informatique", 25);
        Departement d2 = new Departement(2, "Ressources Humaines", 10);
        Departement d3 = new Departement(3, "Finance", 15);


        service.ajouterDepartement(d1);
        service.ajouterDepartement(d2);
        service.ajouterDepartement(d3);


        service.displayDepartement();


        System.out.println("Recherche 'Finance' : " + service.rechercherDepartement("Finance"));



        service.supprimerDepartement(d2);
        service.displayDepartement();





}}

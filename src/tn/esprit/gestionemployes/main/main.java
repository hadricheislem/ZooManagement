package tn.esprit.gestionemployes.main;

import tn.esprit.gestionemployes.entities.Employe;
import tn.esprit.gestionemployes.entities.SocieteArrayList;

public class main {
    public static void main(String[] args) {
        SocieteArrayList s=new SocieteArrayList();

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




    }
}

package tn.esprit.gestionemployes.entities;
import tn.esprit.gestionemployes.entities.Employe;
import tn.esprit.Interfaces.IGestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class SocieteArrayList implements IGestion<Employe> {
    List<Employe> listeEmployes = new ArrayList<>();

    public void ajouterEmploye(Employe e) {
        listeEmployes.add(e);
        System.out.println("ajouter employe : " + e.getNom());
    }

    public boolean rechercherEmploye(String nom) {
        for (int i = 0; i < listeEmployes.size(); i++) {
            if (listeEmployes.get(i).getNom().equals(nom)) {
                return true;
            }
        }
    return false;
    }

    public boolean rechercherEmploye(Employe e) {
        return listeEmployes.contains(e);
    }

    @Override
    public void supprimerEmploye(Employe e) {
        for (int i=0; i<listeEmployes.size();i++){
            if(listeEmployes.get(i).getNom().equals(e.getNom())){
                listeEmployes.remove(i);
                System.out.println("l'employe" + e.getNom()+"supprimé avec succées");

            }
            else {
                System.out.println("l'employe"+e.getNom()+"est ne trouvé pas ");
            }
        }
    }

    public void afficherEmploye(){
        for (int i=0; i<listeEmployes.size();i++){
            System.out.println(i);
        }
    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(listeEmployes);
        System.out.println("listée est trié par id "+ listeEmployes);

    }


    public void trierEmployeParNomDépartementEtGrade() {
        Collections.sort(listeEmployes, (e1, e2) -> {
            if (!e1.getNomDepartement().equalsIgnoreCase(e2.getNomDepartement()))
                return e1.getNomDepartement().compareToIgnoreCase(e2.getNomDepartement());
            if (e1.getGrade() != e2.getGrade())
                return e1.getGrade() - e2.getGrade();
            return e1.getNom().compareToIgnoreCase(e2.getNom());
        });

        System.out.println("liste triée par nom, département et grade");


    }
}

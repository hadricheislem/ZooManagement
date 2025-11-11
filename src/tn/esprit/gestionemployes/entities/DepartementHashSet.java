package tn.esprit.gestionemployes.entities;

import tn.esprit.Interfaces.IDepartement;

import java.util.Comparator;
import java.util.HashSet;
import java.util.TreeSet;



public class DepartementHashSet implements IDepartement <Departement> {
    private HashSet<Departement> departements = new HashSet<>();

    public DepartementHashSet(){

    }


    public void ajouterDepartement(Departement d) {
        departements.add(d);
    }

    public boolean rechercherDepartement(String nom) {
        for (Departement d : departements) {
            if (d.getNom().equals(nom)) {
                return true;
            }
        }
        return false;
    }

    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);

    }

    @Override
    public void supprimerDepartement(Departement d) {
        departements.remove(d);
    }

    public void displayDepartement() {
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    public TreeSet<Departement> trierDepartementByID() {
        TreeSet<Departement> sortedSet = new TreeSet<>(Comparator.comparingInt(Departement::getId));
        sortedSet.addAll(departements);
        return sortedSet;
    }
}

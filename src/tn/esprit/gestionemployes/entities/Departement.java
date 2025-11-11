package tn.esprit.gestionemployes.entities;

import java.util.Objects;

public class Departement {
    private int id;
    private String nom;
    private int nbEmployes ;

    public Departement(){

    }
    public Departement(int id, String nom, int nbEmployes) {
        this.id = id;
        this.nom = nom;
        this.nbEmployes = nbEmployes;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public int getNbEmployes() {
        return nbEmployes;
    }
    public void setNbEmployes(int nbEmployes) {
        this.nbEmployes = nbEmployes;
    }
    @Override
    public String toString() {
        return "Departement némero : "+id+", nom : "+nom+", nbombre d'Employes : "+nbEmployes;
    }

    @Override
    public boolean equals(Object o) {
        if (this== o) {
            return true;
        }
        if (!(o instanceof Employe)) {
            return false;
        }
        Departement a= (Departement) o;
        return id == a.id && a.equals(nom);

    }

}

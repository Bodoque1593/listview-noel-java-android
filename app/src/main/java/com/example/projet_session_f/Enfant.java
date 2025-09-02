package com.example.projet_session_f;

import java.io.Serializable;
import java.util.ArrayList;

public class Enfant implements Serializable {
    private String Nom;
    private  String Prenom;
    private int Age;
    private String Pays;
    private String Ville;
    private String NomUtl;
    private String MotPass;
    private ArrayList<Cadeaux> cadeaux;

    public Enfant(String nom, String prenom, int age, String pays, String ville, String nomUtl, String motPass) {
        Nom = nom;
        Prenom = prenom;
        Age = age;
        Pays = pays;
        Ville = ville;
        NomUtl = nomUtl;
        MotPass = motPass;
        cadeaux = new ArrayList<>();
    }

    public void ajouterCadeau(Cadeaux cadeau) {
        cadeaux.add(cadeau);
    }

    public ArrayList<Cadeaux> getCadeaux() {
        return cadeaux;
    }

    public void setCadeaux(ArrayList<Cadeaux> cadeaux) {
        this.cadeaux = cadeaux;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String nom) {
        Nom = nom;
    }

    public String getPrenom() {
        return Prenom;
    }

    public void setPrenom(String prenom) {
        Prenom = prenom;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        Age = age;
    }

    public String getPays() {
        return Pays;
    }

    public void setPays(String pays) {
        Pays = pays;
    }

    public String getVille() {
        return Ville;
    }

    public void setVille(String ville) {
        Ville = ville;
    }

    public String getNomUtl() {
        return NomUtl;
    }

    public void setNomUtl(String nomUtl) {
        NomUtl = nomUtl;
    }

    public String getMotPass() {
        return MotPass;
    }

    public void setMotPass(String motPass) {
        MotPass = motPass;
    }
}

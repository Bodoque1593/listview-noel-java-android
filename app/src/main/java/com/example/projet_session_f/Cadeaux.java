package com.example.projet_session_f;

public class Cadeaux {

    private String Nom;
    private  String Type;
    private String Descripption;
    private String Utilisateur;

    public String getUtilisateur() {
        return Utilisateur;
    }

    public void setUtilisateur(String utilisateur) {
        Utilisateur = utilisateur;
    }

    public Cadeaux(String nom, String type, String descripption, String utilisateur) {
        Nom = nom;
        Type = type;
        Descripption = descripption;
        Utilisateur = utilisateur;

    }
    
    public String getNom() {
        return Nom;
    }

    public void setNom(String nom) {
        Nom = nom;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }


    public String getDescripption() {
        return Descripption;
    }

    public void setDescripption(String descripption) {
        Descripption = descripption;
    }
}

package sn.edu.ept.milia.ScolariteApi.entities;

public class Lion extends Animal{
    public Lion(String nom){
        super(nom);
    }

    @Override
    public String toString() {
        return "Lion "+getNom();
    }
}

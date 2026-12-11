package sn.edu.ept.milia.ScolariteApi.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Animal {

    private String nom;

    public Animal(){
        System.out.println("constructeur animal sans args");
    }

    public Animal(String nom){
        this.nom=nom;
    }

    @Override
    public String toString() {
        return "Animal nom="+nom;
    }
}

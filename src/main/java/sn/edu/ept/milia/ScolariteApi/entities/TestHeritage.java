package sn.edu.ept.milia.ScolariteApi.entities;

public class TestHeritage {
    static void main() {
        Animal a=new Animal("Simba");
        System.out.println(a.toString());
        System.out.println(a);
        System.out.println(a+"");
        System.out.println("###########");
        Lion l=new Lion("Michel");
        System.out.println(l);
    }
}

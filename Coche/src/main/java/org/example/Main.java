package org.example;
import java.util.HashSet;



public class Main {
    static void main() {
        Coche  Perucarro = new Coche(4,100,"Negro","4323;;2XDS",400);
        Coche  CausaMovil = new Coche(2,80,"Causa","Causa",500);
        Coche  Perrari = new Coche(1,70,"Perrari","Perrari",600);


        HashSet<Coche> Coches = new HashSet<>();
        Coches.add(Perucarro);
        Coches.add(CausaMovil);
        Coches.add(Perrari);

        for(Coche Coche : Coches){
            System.out.println("Velocidad máxima" + Coche.velocidad_max);
            System.out.println("Color" + Coche.color);
            System.out.println("Puertas " + Coche.puerta);
            System.out.println("Matricula" + Coche.matricula);
            System.out.println();
        }
        ordenador Hp = new ordenador("16GB",100,"Intel",400);
        ordenador Asus = new ordenador("16GB",100,"AMD",500);
        ordenador Msi = new ordenador("16GB",100,"Intel",600);



    }
}

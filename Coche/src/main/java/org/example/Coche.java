package org.example;

public class Coche {
    int  puerta;
    int  velocidad_max;
    String color;
    String matricula;
    int precio;

    public Coche(int puerta, int velocidad_max, String color, String matricula, int precio){
        this.puerta = puerta;
        this.velocidad_max = velocidad_max;
        this.color = color;
        this.matricula = matricula;
        this.precio = precio;
    }
    public Coche(){
        this.puerta = 0;
        this.velocidad_max = 0;
        this.color = "";
        this.matricula = "";
        this.precio = 0;

    }
}

package org.example;

public class ordenador {
    String MemoriaRam;
    int CapacidadSSD;
    String Procesador;
    int Precio;

    public ordenador(String MemoriaRam,int CapacidadSSD,String Procesador,int Precio) {
        this.MemoriaRam=MemoriaRam;
        this.CapacidadSSD=CapacidadSSD;
        this.Procesador=Procesador;
        this.Precio=Precio;

    }
    public ordenador() {
        this.MemoriaRam = "";
        this.CapacidadSSD = 0;
        this.Procesador = "";
        this.Precio = 0;


    }
}

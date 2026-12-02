package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

public class Tablero {

    private int ancho;
    private int altura;
    private String nombreJugador;
    private int Barco1, Barco2, Barco3;

    public Tablero(int ancho, int altura, String nombreJugador) {
        this.ancho = ancho;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocarBarco(Barco barco){
        if (barco.getFila() < 0){return false;}
        if (barco.getFila() >= altura){return false;}
        if (barco.getColumna() < 0){return false;}
        if (barco.getColumna() >= ancho){return false;}
        if (barco.isVertical()){
            //if ((barco.getFila() + barco.getLongitud())
        }
        return true;
    }


}

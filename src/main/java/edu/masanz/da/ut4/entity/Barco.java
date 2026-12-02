package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

import java.util.Random;

public class Barco {

    private int fila;
    private int columna;
    private boolean Vertical;
    private int longitud;
    private int vidas;
    private String color;

    public Barco(int fila, int columna, boolean Vertical, int longitud, String color) {
        this.fila = fila;
        this.columna = columna;
        this.Vertical = Vertical;
        this.longitud = longitud;
        if(longitud < Util.LONG_MIN_BARCO){
            this.longitud = Util.LONG_MIN_BARCO;
        }
        if(longitud > Util.LONG_MAX_BARCO){
            this.longitud = Util.LONG_MAX_BARCO;
        }
        this.color = color;
        this.vidas = Util.VIDAS_BARCO;
    }

    public Barco() {
        Random generador = new Random();
        this.fila = generador.nextInt(0, Util.ALTURA_TABLERO);
        this.columna = generador.nextInt(0, Util.ANCHURA_TABLERO);
        if(generador.nextInt(0,2) == 0){
            this.Vertical = true;
        } else {
            this.Vertical = false;
        }
        this.longitud = generador.nextInt(Util.LONG_MIN_BARCO, Util.LONG_MAX_BARCO+1);
        this.vidas = Util.VIDAS_BARCO;
        int numAleatorio = generador.nextInt(0,5);
        switch (numAleatorio){
            case 0 -> this.color = Util.ROJO;
            case 1 -> this.color = Util.AMARILLO;
            case 2 -> this.color = Util.CIAN;
            case 3 -> this.color = Util.MAGENTA;
            case 4 -> this.color = Util.VERDE;
        }
    }

    //region Getters

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isVertical() {
        return Vertical;
    }

    public int getLongitud() {
        return longitud;
    }

    public int getVidas() {
        return vidas;
    }

    public String getColor() {
        return color;
    }

    //endregion


    public boolean estaEn(int fila, int columna){

        if (Vertical){
            if (this.columna != columna){return false;}
            if (fila < this.fila){ return false;}
            if (fila >= this.fila + longitud){return  false;}
        }else {
            if (this.fila != fila){return false;}
            if (columna < this.columna){return  false;}
            if (columna >= this.columna +longitud){return  false;}
        }
        return true;
    }

    public void tocado(int numBarco, String nombreJugador){
        if (estaVivo()){
            vidas--;
            System.out.printf("EL BARCO [%d] DE %s HA SIDO TOCADO\n",
                                numBarco, nombreJugador);
            if (!estaVivo()){ hundido();}
        }
    }

    public void hundido() {
        System.out.println("'Y HUNDIDO!");
    }


    private boolean estaVivo() {
        return vidas > 0;
    }

    @Override
    public String toString() {
        return String.format("%s[%d, %d] EN %s MIDE %d Y TIENE %d VIDAS",
                                color,
                                fila, columna, Vertical?"VERTICAL":"HORIZONTAL", longitud, vidas,
                                Util.RESET);
    }

    static void main(String[] args) {
        Barco barco = new Barco();
        System.out.println(barco);
    }
}

package com.example;
public class Arista extends Pieza {
    public Arista(char color1,char caraColor1,char color2, char caraColor2) {
        super(2);
        this.colores[0] = new Color(color1);
        this.colores[1] = new Color(color2);
        this.colorCara[0] = new ColorCara(color1, caraColor1);
        this.colorCara[1] = new ColorCara(color2, caraColor2);

    }
}
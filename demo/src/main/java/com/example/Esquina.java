package com.example;
public class Esquina extends Pieza {
    public Esquina(char color1,char caraColor1,char color2, char caraColor2,char color3, char caraColor3) {
        super(3);
        this.colores[0] = new Color(color1);
        this.colores[1] = new Color(color2);
        this.colores[2] = new Color(color3);
        this.colorCara[0] = new ColorCara(color1, caraColor1);
        this.colorCara[1] = new ColorCara(color2, caraColor2);
        this.colorCara[2] = new ColorCara(color3, caraColor3);
        
    }
}
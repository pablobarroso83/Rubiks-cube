package com.example;
public class Centro extends Pieza {
    public Centro(char color1,char caraColor1) {
        super(1);
        this.colores[0] = new Color(color1);
        this.colorCara[0] = new ColorCara(color1, caraColor1);
      

    }
}

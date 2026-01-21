package com.example;
public class Color {
    String[] colores = {"WHITE","YELLOW","RED","ORANGE","BLUE","GREEN"};
    String valorColor;

    public Color(char inicialColor){
        switch (Character.toLowerCase(inicialColor)){
            case 'w': this.valorColor = colores[0];
                break;
            case 'y': this.valorColor = colores[1];
                break;
            case 'r': this.valorColor = colores[2];
                break;
            case 'o': this.valorColor = colores[3];
                break;
            case 'b': this.valorColor = colores[4];
                break;
            case 'g': this.valorColor = colores[5];
                break;
            default : this.valorColor = "NULL";

        }
    }
}
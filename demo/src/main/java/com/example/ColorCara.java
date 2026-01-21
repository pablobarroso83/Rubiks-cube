package com.example;
public class ColorCara {
    char color;
    char cara;

    public ColorCara(char color1, char caraColor1){

        this.color = color1;
        this.cara = caraColor1;
    }
    public char getCara(){
        return cara;
    }
    public char getColor(){
        return color;
    }
    public void setCara(char nuevaCara){
        this.cara = nuevaCara;
    }
}

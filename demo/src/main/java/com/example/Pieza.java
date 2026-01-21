package com.example;
public abstract class Pieza {
    Color[]colores;
    private int x;
    private int y;
    private int z;
    ColorCara[] colorCara;
    int ID;

    public Pieza(int numCarasVisibles) {
        colores = new Color[numCarasVisibles];
        this.colorCara = new ColorCara[numCarasVisibles];
        

    }
    
    public void setID(int ID){
        this.ID = ID;
    }
    public int getID(){
        return this.ID;
    }

    public Color[] getColores() {
        return colores;
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public int getZ(){
        return  z;
    }

    public void setPosiciones(int x,int y, int z){
        this.x=x;
        this.y=y;
        this.z=z;
    }
    
}
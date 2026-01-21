package com.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;

public class ControladorCuboRubik {
    private static final int CUBE_SIZE = 3;
    private static final double STICKER_SIZE = 45;
    private static final double SIZE = 50;
    private static final double GAP = 2.5;
    public Box[][][] cubitos = new Box[CUBE_SIZE][CUBE_SIZE][CUBE_SIZE];
    public Map<Box, List<Box>> stickersCubito = new HashMap<>();
    Group grupoCubo;
    Cubo cubo;

    public ControladorCuboRubik(Group grupoCubo, Cubo cubo) {
        this.grupoCubo = grupoCubo;

        this.cubo = cubo;
        pintarCubo();

    }

    public Map<Box, List<Box>> getStickersCubito() {
        return this.stickersCubito;
    }

    public void setStickersCubito(Map<Box, List<Box>> nuevostickersCubito) {
        this.stickersCubito = nuevostickersCubito;

    }

    public Box[][][] getCubitos() {
        return this.cubitos;
    }

    public int getCubeSize() {
        return CUBE_SIZE;
    }

    public double getSize() {
        return SIZE;
    }

    public double getStickerSize() {
        return STICKER_SIZE;
    }

    public Box createSticker(double tamaño, PhongMaterial material) {
        Box sticker = new Box(tamaño, tamaño, 1);
        sticker.setMaterial(material);
        return sticker;
    }

    public void pintarCubo() {
        for (Pieza pieza : cubo.getPiezas()) {

            int x = pieza.getX();
            int y = pieza.getY();
            int z = pieza.getZ();

            Box cubito = new Box(SIZE, SIZE, SIZE);
            cubito.setMaterial(new PhongMaterial(Color.VIOLET));
            cubito.setTranslateX(x * (SIZE + GAP));
            cubito.setTranslateY(y * (SIZE + GAP));
            cubito.setTranslateZ(z * (SIZE + GAP));
            grupoCubo.getChildren().add(cubito);
            cubitos[x][y][z] = cubito;
        }

        System.out.println("Cubitos colocados");
        updateStickers();

    }

    public void updateStickers() {
        // Limpiar todos los stickers actuales
        stickersCubito.forEach((cubito, stickers) -> {
            grupoCubo.getChildren().removeAll(stickers);
        });
        stickersCubito.clear();

        for (Pieza pieza : cubo.getPiezas()) {
            int x = pieza.getX();
            int y = pieza.getY();
            int z = pieza.getZ();

            // Obtener el cubito correspondiente en la matriz
            Box cubito = cubitos[x][y][z];
            List<Box> stickers = new ArrayList<>();

            // Crear y posicionar los stickers segun colores y caras de la pieza
            for (ColorCara colorCara : pieza.colorCara) {
                Box sticker = createSticker(STICKER_SIZE, getMaterialForColor(colorCara.color));
                posicionarSticker(cubito, sticker, colorCara.cara, pieza);
                grupoCubo.getChildren().add(sticker);
                stickers.add(sticker);
            }
            stickersCubito.put(cubito, stickers);
        }
    }

    private void posicionarSticker(Box cubito, Box sticker, char cara, Pieza pieza) {
        double offset = SIZE / 2 + 0.5;
        

        switch (cara) {
            case 'l':

                sticker.setTranslateX(pieza.getX() * (SIZE + GAP) - offset);
                sticker.setTranslateY(pieza.getY() * (SIZE + GAP));
                sticker.setTranslateZ(pieza.getZ() * (SIZE + GAP));
                sticker.setRotationAxis(Rotate.Y_AXIS);
                sticker.setRotate(90);

                break;
            case 'r':

                sticker.setTranslateX(pieza.getX() * (SIZE + GAP) + offset);
                sticker.setTranslateY(cubito.getTranslateY());
                sticker.setTranslateZ(cubito.getTranslateZ());
                sticker.setRotationAxis(Rotate.Y_AXIS);
                sticker.setRotate(-90);

                break;
            case 'u':

                sticker.setTranslateX(pieza.getX() * (SIZE + GAP));
                sticker.setTranslateY(pieza.getY() * (SIZE + GAP) - offset);
                sticker.setTranslateZ(pieza.getZ() * (SIZE + GAP));
                sticker.setRotationAxis(Rotate.X_AXIS);
                sticker.setRotate(90);

                break;
            case 'd':

                sticker.setTranslateX(pieza.getX() * (SIZE + GAP));
                sticker.setTranslateY(pieza.getY() * (SIZE + GAP) + offset);
                sticker.setTranslateZ(pieza.getZ() * (SIZE + GAP));
                sticker.setRotationAxis(Rotate.X_AXIS);
                sticker.setRotate(-90);

                break;
            case 'b':

                sticker.setTranslateX(pieza.getX() * (SIZE + GAP));
                sticker.setTranslateY(pieza.getY() * (SIZE + GAP));
                sticker.setTranslateZ(pieza.getZ() * (SIZE + GAP) + offset);
                sticker.setRotationAxis(Rotate.Y_AXIS);
                sticker.setRotate(180);

                break;
            case 'f':

                sticker.setTranslateX(pieza.getX() * (SIZE + GAP));
                sticker.setTranslateY(pieza.getY() * (SIZE + GAP));
                sticker.setTranslateZ(pieza.getZ() * (SIZE + GAP) - offset);
                sticker.setRotationAxis(Rotate.Y_AXIS);

                break;
        }
       /*System.out.println("ID: " + pieza.getID());
        System.out.println("\nPOSICION PIEZA: " + pieza.getX() + "   " + pieza.getY() + "   " + pieza.getZ());
        System.out.println("POSICION CUBITO: " + cubito.getTranslateX() + "   " + cubito.getTranslateY() + "   "
                + cubito.getTranslateZ());
        System.out.println("CARA: " + cara);
        System.out.println("POSICION STICKER   " + sticker.getTranslateX() + "   " + sticker.getTranslateY() + "   "
                + sticker.getTranslateZ()); */ 
    }

    public void updateCubitos() {
        Box[][][] tempCubitos = new Box[CUBE_SIZE][CUBE_SIZE][CUBE_SIZE];

        for (int x = 0; x < CUBE_SIZE; x++) {
            for (int y = 0; y < CUBE_SIZE; y++) {
                for (int z = 0; z < CUBE_SIZE; z++) {
                    tempCubitos[x][y][z] = cubitos[x][y][z];
                }
            }
        }
        for (Pieza pieza : cubo.getPiezas()) {
            int x = pieza.getX();
            int y = pieza.getY();
            int z = pieza.getZ();

            tempCubitos[x][y][z].setTranslateX(x * (SIZE + GAP));
            tempCubitos[x][y][z].setTranslateY(y * (SIZE + GAP));
            tempCubitos[x][y][z].setTranslateZ(z * (SIZE + GAP));
        }
        cubitos = tempCubitos;
    }

    private PhongMaterial getMaterialForColor(char color) {
        switch (color) {
            case 'o':
                return new PhongMaterial(Color.ORANGE);
            case 'r':
                return new PhongMaterial(Color.RED);
            case 'w':
                return new PhongMaterial(Color.WHITE);
            case 'y':
                return new PhongMaterial(Color.YELLOW);
            case 'b':
                return new PhongMaterial(Color.BLUE);
            case 'g':
                return new PhongMaterial(Color.GREEN);
            default:
                return null;
        }
    }

    public void mezclar() {
        int contador = 0;
        while (contador < 35) {
            int move = (int) (Math.random() * 6);
            switch (move) {
                case 0:
                    cubo.mover('r');
                    break;
                case 1:
                    cubo.mover('l');
                    break;

                case 2:
                    cubo.mover('f');
                    break;

                case 3:
                    cubo.mover('b');
                    break;

                case 4:
                    cubo.mover('u');
                    break;

                case 5:
                    cubo.mover('d');
                    break;

            }
            updateCubitos();
            updateStickers();
            contador++;
        }
    }

    public void realizarMovimientos(String secuencia) {
        secuencia = secuencia.toLowerCase();
        String[] partes = secuencia.split(",");
        for (String parte : partes) {
            switch (parte) {
                case "r":
                    cubo.mover('r');
                    break;
                case "r'":
                    cubo.mover('r');
                    cubo.mover('r');
                    cubo.mover('r');
                    break;

                case "l":
                    cubo.mover('l');
                    break;

                case "l'":
                    cubo.mover('l');
                    cubo.mover('l');
                    cubo.mover('l');
                    break;

                case "f":
                    cubo.mover('f');
                    break;

                case "f'":
                    cubo.mover('f');
                    cubo.mover('f');
                    cubo.mover('f');
                    break;

                case "d":
                    cubo.mover('d');
                    break;

                case "d'":
                    cubo.mover('d');
                    cubo.mover('d');
                    cubo.mover('d');
                    break;

                case "u":
                    cubo.mover('u');
                    break;

                case "u'":
                    cubo.mover('u');
                    cubo.mover('u');
                    cubo.mover('u');
                    break;

                case "b":
                    cubo.mover('b');
                    break;

                case "b'":
                    cubo.mover('b');
                    cubo.mover('b');
                    cubo.mover('b');
                    break;

            }
            updateCubitos();
            updateStickers();

        }

    }
}

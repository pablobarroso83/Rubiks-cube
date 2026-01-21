package com.example;

public class Cubo {
    private Centro[] centros;
    private Arista[] aristas;
    private Esquina[] esquinas;
    private Pieza[] piezas;

    public Cubo() {
        centros = new Centro[6];
        aristas = new Arista[12];
        esquinas = new Esquina[8];
        piezas = new Pieza[27];

        colocarPiezas();

    }

    public Pieza[] getPiezas() {
        return this.piezas;
    }

    public void setPiezas(Pieza[] piezas) {
        this.piezas = piezas;
    }

    public void colocarPiezas() {
        // Añadir piezas en el orden que se deberian crear en el cubo
        
        this.piezas[0] = new Esquina('r', 'f', 'w', 'u', 'g', 'l'); // Esquina FUL ------------------------0
        this.piezas[1] = new Arista('g', 'l', 'w', 'u'); // Arista UL ------------------------1
        this.piezas[2] = new Esquina('o', 'b', 'w', 'u', 'g', 'l'); // Esquina BUL ------------------------2
        this.piezas[3] = new Arista('r', 'f', 'g', 'l'); // Arista FL ------------------------3
        this.piezas[4] = new Centro('g', 'l'); // Cara L (verde) ------------------------4
        this.piezas[5] = new Arista('o', 'b', 'g', 'l'); // Arista BL ------------------------5
        this.piezas[6] = new Esquina('r', 'f', 'y', 'd', 'g', 'l'); // Esquina FDL------------------------6
        this.piezas[7] = new Arista('g', 'l', 'y', 'd'); // Arista LD ------------------------7
        this.piezas[8] = new Esquina('o', 'b', 'y', 'd', 'g', 'l'); // Esquina BDL ------------------------8
        this.piezas[9] = new Arista('r', 'f', 'w', 'u'); // Arista FU ------------------------9
        this.piezas[10] = new Centro('w', 'u'); // Cara U (blanco) ------------------------10
        this.piezas[11] = new Arista('o', 'b', 'w', 'u'); // Arista UB ------------------------11
        this.piezas[12] = new Centro('r', 'f'); // Cara F (rojo) ------------------------12
        this.piezas[13] = new Centro('x', 'x'); // Central ------------------------13
        this.piezas[14] = new Centro('o', 'b'); // Cara B (naranja) ------------------------14
        this.piezas[15] = new Arista('r', 'f', 'y', 'd'); // Arista FD------------------------15
        this.piezas[16] = new Centro('y', 'd'); // Cara D (amarillo) ------------------------16
        this.piezas[17] = new Arista('o', 'b', 'y', 'd'); // Arista BD -----------------------17
        this.piezas[18] = new Esquina('r', 'f', 'w', 'u', 'b', 'r'); // Esquina FUR ------------------------18
        this.piezas[19] = new Arista('b', 'r', 'w', 'u'); // Arista UR ------------------------19
        this.piezas[20] = new Esquina('o', 'b', 'w', 'u', 'b', 'r'); // Esquina BUR ------------------------20
        this.piezas[21] = new Arista('r', 'f', 'b', 'r'); // Arista FR ------------------------21
        this.piezas[22] = new Centro('b', 'r'); // Cara R (azul) ------------------------22
        this.piezas[23] = new Arista('o', 'b', 'b', 'r'); // Arista BR ------------------------23
        this.piezas[24] = new Esquina('r', 'f', 'y', 'd', 'b', 'r'); // Esquina FDR ------------------------24
        this.piezas[25] = new Arista('b', 'r', 'y', 'd'); // Arista RD ------------------------25
        this.piezas[26] = new Esquina('o', 'b', 'y', 'd', 'b', 'r'); // Esquina BDR ------------------------26
        int indice = 0;
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    piezas[indice].setPosiciones(x, y, z);
                    piezas[indice].setID(indice);
                    indice++;
                }
            }
        }

    }

    public void mover(char caraRotada) {
        char movimiento = Character.toLowerCase(caraRotada);
        switch (movimiento) {
            case 'f':
                rotarEjeZ(movimiento);
                break;
            case 'b':
                rotarEjeZ(movimiento);
                rotarEjeZ(movimiento);
                rotarEjeZ(movimiento);
                break;
            case 'r':
                rotarEjeX(movimiento);
                break;
            case 'l':
                rotarEjeX(movimiento);
                rotarEjeX(movimiento);
                rotarEjeX(movimiento);
                break;
            case 'u':
                rotarEjeY(movimiento);
                break;
            case 'd':
                rotarEjeY(movimiento);
                rotarEjeY(movimiento);
                rotarEjeY(movimiento);
                break;
            default:
                System.out.println("INSERTE UN MOVIMIENTO VALIDO");
        }
    }

    public void rotarEjeY(char caraRotada) {
        char[] posicionesRespectoEjeY = { 'f', 'l', 'b', 'r' };
        int[][] posicionesPosiblesAristasU = {
                { 1, 0, 0 }, { 0, 0, 1 }, { 1, 0, 2 }, { 2, 0, 1 } };
        int[][] posicionesPosiblesEsquinasU = {
                { 0, 0, 0 }, { 0, 0, 2 }, { 2, 0, 2 }, { 2, 0, 0 }
        };
        int[][] posicionesPosiblesAristasD = {
                { 1, 2, 0 }, { 0, 2, 1 }, { 1, 2, 2 }, { 2, 2, 1 } };
        int[][] posicionesPosiblesEsquinasD = {
                { 0, 2, 0 }, { 0, 2, 2 }, { 2, 2, 2 }, { 2, 2, 0 }
        };

        for (Pieza pieza : piezas) {
            for (int i = 0; i < pieza.colorCara.length; i++) {
                if (pieza.colorCara[i].getCara() == caraRotada) { // Si la pieza esta en la cara afectada
                    for (int j = 0; j < pieza.colorCara.length; j++) {
                        if (pieza.colorCara[j].getCara() != caraRotada) { // Si esta orientada a la caa afectada no
                                                                          // cambia si no si
                            char caraActual = pieza.colorCara[j].getCara();
                            int indicePos = 0;
                            while (caraActual != posicionesRespectoEjeY[indicePos]) {
                                indicePos = (indicePos + 1) % posicionesRespectoEjeY.length;
                            }
                            indicePos = (indicePos + 1) % posicionesRespectoEjeY.length;
                            pieza.colorCara[j].setCara(posicionesRespectoEjeY[indicePos]);

                        }
                        
                    }
                    //Rotar posiciones
                    if (pieza.getY()==0) {
                        if (pieza instanceof Arista) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),
                                    posicionesPosiblesAristasU);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        } else if (pieza instanceof Esquina) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),
                                    posicionesPosiblesEsquinasU);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        }
                    }else if(pieza.getY() == 2 ){
                        if (pieza instanceof Arista) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),
                                    posicionesPosiblesAristasD);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        } else if (pieza instanceof Esquina) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),
                                    posicionesPosiblesEsquinasD);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        }
                    }
                }
            }
        }
            }
        

    public void rotarEjeX(char caraRotada) {
        char[] posicionesRespectoEjeX = { 'u', 'b', 'd', 'f' };
        int[][] posicionesPosiblesParaAristasR = {
                { 2, 0, 1 }, { 2, 1, 2 }, { 2, 2, 1 }, { 2, 1, 0 }
        };
        int[][] posicionesPosiblesEsquinasR = {
                { 2, 0, 0 }, { 2, 0, 2 }, { 2, 2, 2 }, { 2, 2, 0 }
        };
        int[][] posicionesPosiblesParaAristasL = {
                { 0, 0, 1 }, { 0, 1, 2 }, { 0, 2, 1 }, { 0, 1, 0 }
        };
        int[][] posicionesPosiblesEsquinasL = {
                { 0, 0, 0 }, { 0, 0, 2 }, { 0, 2, 2 }, { 0, 2, 0 }
        };


        // Rotar caras de las piezas
        for (Pieza pieza : piezas) {
            for (int i = 0; i < pieza.colorCara.length; i++) {
                if (pieza.colorCara[i].getCara() == caraRotada) { // Si la pieza está en la cara afectada
                    for (int j = 0; j < pieza.colorCara.length; j++) {
                        if (pieza.colorCara[j].getCara() != caraRotada) {
                            char caraActual = pieza.colorCara[j].getCara();
                            int indicePos = 0;
                            while (caraActual != posicionesRespectoEjeX[indicePos]) {
                                indicePos = (indicePos + 1) % posicionesRespectoEjeX.length;
                            }
                            indicePos = (indicePos + 1) % posicionesRespectoEjeX.length;
                            pieza.colorCara[j].setCara(posicionesRespectoEjeX[indicePos]);
                        }
                    }
                    //Rotar posiciones piezas
                    if (pieza.getX() == 2 ) {
                        if (pieza instanceof Arista) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),
                                    posicionesPosiblesParaAristasR);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        } else if (pieza instanceof Esquina) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),
                                    posicionesPosiblesEsquinasR);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        }
                    }else if(pieza.getX() == 0){
                        if (pieza instanceof Arista) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),
                                    posicionesPosiblesParaAristasL);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        } else if (pieza instanceof Esquina) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),
                                    posicionesPosiblesEsquinasL);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        }
                    }
                }
            }
        }

    }

    public void rotarEjeZ(char caraRotada) {
        char[] posicionesRespectoEjeZ = { 'l', 'u', 'r', 'd' };
        int[][] posicionesPosiblesAristasF = {
                { 1, 0, 0 }, { 2, 1, 0 }, { 1, 2, 0 }, { 0, 1, 0 }
        };
        int[][] posicionesPosiblesEsquinasF = {
                { 0, 0, 0 }, { 2, 0, 0 }, { 2, 2, 0 }, { 0, 2, 0 }
        };
        int[][] posicionesPosiblesAristasD = {
                { 1, 0, 2 }, { 2, 1, 2 }, { 1, 2, 2 }, { 0, 1, 2 }
        };
        int[][] posicionesPosiblesEsquinasD = {
                { 0, 0, 2 }, { 2, 0, 2 }, { 2, 2, 2 }, { 0, 2, 2 }
        };

        for (Pieza pieza : piezas) {
            for (int i = 0; i < pieza.colorCara.length; i++) {
                if (pieza.colorCara[i].getCara() == caraRotada) { // Si la pieza esta en la cara afectada
                    for (int j = 0; j < pieza.colorCara.length; j++) {
                        if (pieza.colorCara[j].getCara() != caraRotada) {
                            char caraActual = pieza.colorCara[j].getCara();
                            int indicePos = 0;
                            while (caraActual != posicionesRespectoEjeZ[indicePos]) {
                                indicePos = (indicePos + 1) % posicionesRespectoEjeZ.length;
                            }
                            indicePos = (indicePos + 1) % posicionesRespectoEjeZ.length;
                            pieza.colorCara[j].setCara(posicionesRespectoEjeZ[indicePos]);
                        }
                    }
                    if (pieza.getZ() == 0) {
                        if (pieza instanceof Arista) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),posicionesPosiblesAristasF);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        } else if (pieza instanceof Esquina) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),posicionesPosiblesEsquinasF);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        }
                    }else if(pieza.getZ() == 2 ){
                        if (pieza instanceof Arista) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),posicionesPosiblesAristasD);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        } else if (pieza instanceof Esquina) {
                            int[] nuevasPosiciones = obtenerNuevasPosiciones(pieza.getX(), pieza.getY(), pieza.getZ(),posicionesPosiblesEsquinasD);
                            pieza.setPosiciones(nuevasPosiciones[0], nuevasPosiciones[1], nuevasPosiciones[2]);
                        }
                    }

                }
            }

        }
    }



    private int[] obtenerNuevasPosiciones(int x, int y, int z, int[][] posicionesPosibles) {
        for (int i = 0; i < posicionesPosibles.length; i++) {
            int[] pos = posicionesPosibles[i];
            if (x == pos[0] && y == pos[1] && z == pos[2]) {
                int siguienteIndice = (i + 1) % posicionesPosibles.length;
                return posicionesPosibles[siguienteIndice];
            }
        }
        return new int[] { x, y, z }; // Si no se encuentra una posición coincidente, devolver la misma
    }

    public char encontrarCentro(char cara) {
        int i = 0;
        while (i < centros.length) {
            if (centros[i].colorCara[0].getCara() == cara) {
                return centros[i].colorCara[0].getColor();
            } else {
                i++;
            }
        }
        return 'x';
    }

    public char encontrarArista(char cara1, char cara2, char caraBuscada) {
        for (Arista arista : aristas) {
            // System.out.println("Buscando en arista: " + arista.toString());
            boolean encontrado1 = false;
            boolean encontrado2 = false;
            int indice1 = -1;
            int indice2 = -1;

            for (int i = 0; i < arista.colorCara.length; i++) {
                if (arista.colorCara[i].getCara() == cara1) {
                    encontrado1 = true;
                    indice1 = i;
                }
                if (arista.colorCara[i].getCara() == cara2) {
                    encontrado2 = true;
                    indice2 = i;
                }
            }

            // System.out.println( encontrado1 + ", " +
            // encontrado2);

            if (encontrado1 && encontrado2) {
                if (arista.colorCara[indice1].getCara() == caraBuscada) {
                    return arista.colorCara[indice1].getColor();
                } else if (arista.colorCara[indice2].getCara() == caraBuscada) {
                    return arista.colorCara[indice2].getColor();
                }
            }
        }
        return 'x';
    }

    public char encontrarEsquina(char cara1, char cara2, char cara3, char caraBuscada) {
        for (Esquina esquina : esquinas) {
            boolean encontrado1 = false;
            boolean encontrado2 = false;
            boolean encontrado3 = false;
            int indice1 = -1;
            int indice2 = -1;
            int indice3 = -1;

            for (int i = 0; i < esquina.colorCara.length; i++) {
                if (esquina.colorCara[i].getCara() == cara1) {
                    encontrado1 = true;
                    indice1 = i;
                }
                if (esquina.colorCara[i].getCara() == cara2) {
                    encontrado2 = true;
                    indice2 = i;
                }
                if (esquina.colorCara[i].getCara() == cara3) {
                    encontrado3 = true;
                    indice3 = i;
                }
            }

            if (encontrado1 && encontrado2 && encontrado3) {
                if (esquina.colorCara[indice1].getCara() == caraBuscada) {
                    return esquina.colorCara[indice1].getColor();
                } else if (esquina.colorCara[indice2].getCara() == caraBuscada) {
                    return esquina.colorCara[indice2].getColor();
                } else if (esquina.colorCara[indice3].getCara() == caraBuscada) {
                    return esquina.colorCara[indice3].getColor();
                }
            }
        }
        return 'x';
    }

    public void imprimirCaraF() {
        // Imprimir cara F
        System.out.println("           " + encontrarEsquina('f', 'u', 'l', 'f') + " " + encontrarArista('f', 'u', 'f')
                + " " + encontrarEsquina('f', 'u', 'r', 'f'));
        System.out.println("           " + encontrarArista('f', 'l', 'f') + " " + encontrarCentro('f') + " "
                + encontrarArista('f', 'r', 'f'));
        System.out.println("           " + encontrarEsquina('f', 'l', 'd', 'f') + " " + encontrarArista('f', 'd', 'f')
                + " " + encontrarEsquina('f', 'd', 'r', 'f'));
    }

    public void imprimirCaraD() {
        // Imprimir cara D
        System.out.println("           " + encontrarEsquina('d', 'l', 'f', 'd') + " " + encontrarArista('d', 'f', 'd')
                + " " + encontrarEsquina('d', 'r', 'f', 'd'));
        System.out.println("           " + encontrarArista('d', 'l', 'd') + " " + encontrarCentro('d') + " "
                + encontrarArista('d', 'r', 'd'));
        System.out.println("           " + encontrarEsquina('d', 'l', 'b', 'd') + " " + encontrarArista('d', 'b', 'd')
                + " " + encontrarEsquina('d', 'r', 'b', 'd'));
    }

    public void imprimirCaraB() {
        // Esquinas
        char esquina1 = encontrarEsquina('b', 'u', 'l', 'b');
        char esquina2 = encontrarEsquina('b', 'u', 'r', 'b');
        char esquina3 = encontrarEsquina('b', 'd', 'r', 'b');
        char esquina4 = encontrarEsquina('b', 'd', 'l', 'b');

        // Aristas
        char arista1 = encontrarArista('b', 'u', 'b');
        char arista2 = encontrarArista('b', 'r', 'b');
        char arista3 = encontrarArista('b', 'd', 'b');
        char arista4 = encontrarArista('b', 'l', 'b');

        // Centro
        char centro = encontrarCentro('b'); // centro

        // Imprimir cara B rotada 180 grados
        System.out.printf("           %c %c %c\n", esquina4, arista3, esquina3);
        System.out.printf("           %c %c %c\n", arista4, centro, arista2);
        System.out.printf("           %c %c %c\n", esquina1, arista1, esquina2);
    }

    public void imprimirCarasLUR() {
        // Caras L y R rotadas
        char lEsquina1 = encontrarEsquina('l', 'u', 'b', 'l');
        char lEsquina2 = encontrarEsquina('l', 'd', 'b', 'l');
        char lEsquina3 = encontrarEsquina('l', 'd', 'f', 'l');
        char lEsquina4 = encontrarEsquina('l', 'u', 'f', 'l');
        char lArista1 = encontrarArista('l', 'u', 'l');
        char lArista2 = encontrarArista('l', 'd', 'l');
        char lArista3 = encontrarArista('l', 'f', 'l');
        char lArista4 = encontrarArista('l', 'b', 'l');

        char rEsquina1 = encontrarEsquina('r', 'u', 'f', 'r');
        char rEsquina2 = encontrarEsquina('r', 'u', 'b', 'r');
        char rEsquina3 = encontrarEsquina('r', 'd', 'b', 'r');
        char rEsquina4 = encontrarEsquina('r', 'd', 'f', 'r');
        char rArista1 = encontrarArista('r', 'u', 'r');
        char rArista2 = encontrarArista('r', 'd', 'r');
        char rArista3 = encontrarArista('r', 'f', 'r');
        char rArista4 = encontrarArista('r', 'b', 'r');

        System.out.printf("     %c %c %c", lEsquina2, lArista4, lEsquina1);
        System.out.printf(" %c %c %c", encontrarEsquina('b', 'u', 'l', 'u'), encontrarArista('b', 'u', 'u'),
                encontrarEsquina('b', 'u', 'r', 'u'));
        System.out.printf(" %c %c %c\n", rEsquina2, rArista4, rEsquina3);

        System.out.printf("     %c %c %c", lArista2, encontrarCentro('l'), lArista1);
        System.out.printf(" %c %c %c", encontrarArista('l', 'u', 'u'), encontrarCentro('u'),
                encontrarArista('r', 'u', 'u'));
        System.out.printf(" %c %c %c\n", rArista1, encontrarCentro('r'), rArista2);

        System.out.printf("     %c %c %c", lEsquina3, lArista3, lEsquina4);
        System.out.printf(" %c %c %c", encontrarEsquina('f', 'u', 'l', 'u'), encontrarArista('f', 'u', 'u'),
                encontrarEsquina('f', 'u', 'r', 'u'));
        System.out.printf(" %c %c %c\n", rEsquina1, rArista3, rEsquina4);
    }

    public void imprimirCubo() {

        imprimirCaraD();
        imprimirCaraB();
        imprimirCarasLUR();
        imprimirCaraF();

    }

}

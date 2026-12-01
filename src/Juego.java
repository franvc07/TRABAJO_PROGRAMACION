
public class Juego {
    public static void main(String[] args) {

        //Definr variables y tal (codigo que no se repetira)

        String[][] mapa = {
                {"0",     "pared",     "pared",  "pared", "pared",         "0",},
                {"0",     "0",          "0",     "0",     "bermudo",       "0",},
                {"0",     "0",          "0",     "pared", "pared",         "caja",},
                {"notas", "0",          "pared", "pared", "pared",         "pared",},
                {"0",     "0",          "0",     "0",     "escaleras",     "puerta",},
                {"0",     "estanterias","0",     "0",     "pared",         "pared",}

        };
        char accionPrincipalTurno = 0;
        char[] accionesPosibles = {'w', 'a' ,'s', 'd', 'm', 'ñ', 'e', 'y', 'n'};
        int[] posision = {1, 2};
        boolean abandonarPartida = false;
        boolean[][] explorado;
        explorado = new boolean[mapa.length][mapa.length];

        //==============================================
        //==============================================

        do {

            //Bucle que se repite hasta que ganas o sales del juego

            //Calcular exploración
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int filaActual = posision[0] - 1 + i;
                    int colActual = posision[1] - 1 + j;

                    // Revisar si se sale por arriba, abajo, izquierda o derecha
                    if (filaActual < 0 || filaActual >= mapa.length || colActual < 0 || colActual >= mapa[i].length) {
                        continue;
                    }

                    //Marcar como exploradas las casillas
                    explorado[colActual][filaActual] = true;
                }
            }

            //================================================================
            //Textos al iniciar el turno
            accionPrincipalTurno = Textos.TextoInicial(mapa, accionesPosibles, posision, accionPrincipalTurno);

            //Acciones turno
            switch (accionPrincipalTurno) {

                //===========================================================
                //MOVIMIENTO

                case 'w':
                    // Mover arriba
                    if (posision[1] > 0) {
                        if (mapa[posision[1] - 1][posision[0]] != "pared") {
                            posision[1] = posision[1] - 1;
                            System.out.println("Te mueves arriba, posicion j es " + posision[1]);
                        } else {
                            System.out.println("Movimiento bloqueado por pared");
                            MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                        }
                    } else {
                        System.out.println("No puedes ir ahi");
                        MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                    }

                    break;
                case 'a':
                    // Mover izquierda
                    if (posision[0] > 0) {
                        if (mapa[posision[1] ][posision[0] - 1] != "pared") {
                            posision[0] = posision[0] - 1;
                            System.out.println("Te mueves a la izquierda, posicion j es " + posision[0]);
                        } else {
                            System.out.println("Movimiento bloqueado por pared");
                            MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                        }
                    } else {
                        System.out.println("No puedes ir ahi");
                        MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                    }

                    break;
                case 's':
                    // Mover abajo
                    if (posision[1] + 1 < mapa.length) {
                        if (mapa[posision[1] + 1][posision[0]] != "pared") {
                            posision[1] = posision[1] + 1;
                            System.out.println("Te mueves hacia abajo, posicion j es " + posision[1]);
                        } else {
                            System.out.println("Movimiento bloqueado por pared");
                            MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                        }
                    } else {
                        System.out.println("No puedes ir ahi");
                        MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                    }

                    break;
                case 'd':
                    // Mover derecha
                    if (posision[0] + 1 < mapa.length) {
                        if (mapa[posision[1] ][posision[0] + 1] != "pared") {
                            posision[0] = posision[0] + 1;
                            System.out.println("Te mueves a la derecha, posicion j es " + posision[0]);
                        } else {
                            System.out.println("Movimiento bloqueado por pared");
                            MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                        }
                    } else {
                        System.out.println("No puedes ir ahi");
                        MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                    }
                    break;

                    //============================================
                    //Otras acciones

                case 'm':
                    // Abrir mapa
                    System.out.println("Abriendo mapa");
                    AbrirMapa(mapa,explorado, accionesPosibles, posision);
                    break;
                case 'ñ':
                    // Abrir mapa
                    abandonarPartida = true;
                    break;

                case 'e':
                    // Interactuar objeto
                    InteractuarObjeto(mapa, accionesPosibles, posision);
                    break;
                default:
                    // Opción por si acaso entra otra letra
                    System.out.println("Acción no válida");
                    break;
            }

            //=====================================
            //=====================================

            //Terminar bucle si ganas o abandonas

        } while (abandonarPartida == false);

        if (abandonarPartida == true) {
            System.out.println("fin de la partida");
        } else {
            System.out.println("has ganao");
        }

    }

    //===========================================
    //===========================================
    //MAPA

    public static void AbrirMapa(String[][] mapa, boolean[][] explorado, char[] accionesPosibles, int[] posision) {

        for (int i = 0; i < mapa.length; i++) {

            //Vorde arriba (deco)
            for (int j = 0; j < mapa.length -1; j++) {
                System.out.print("+-------------");
            }
            //pico derecha(deco)
            System.out.print("+-------------+");
            System.out.println(" ");

            //Lineas antes de las ubicaciones (deco)
            for (int j = 0; j < 2; j++) {
                //Lineas verticales
                for (int k = 0; k < mapa.length; k++) {
                    System.out.print("|             ");
                }
                //Fin derecha de las lineas (deco)
                System.out.print("|");
                System.out.println(" ");
            }

            //UBICACIONES
            for (int j = 0; j < mapa.length; j++) {

                if (posision[1] == i && posision[0] == j) {
                    System.out.print("|      Tu     ");
                } else {

                    if (explorado[i][j] == true) {
                        if (mapa[i][j] == "0") {System.out.print("|  explorado  ");}
                        if (mapa[i][j] == "pared") {System.out.print("|    pared    ");}
                        if (mapa[i][j] == "estanterias") {System.out.print("| estanterias ");}
                        if (mapa[i][j] == "escaleras") {System.out.print("|  escaleras  ");}
                        if (mapa[i][j] == "bermudo") {System.out.print("|    bermudo  ");}
                        if (mapa[i][j] == "notas") {System.out.print("|    notas    ");}
                        if (mapa[i][j] == "puerta") {System.out.print("|     puerta  ");}

                    } else {
                        System.out.print("| inexplorado ");
                    }
                }
            }

            //Fin derecha de las lineas (deco)
            System.out.print("|");
            System.out.println(" ");

            //Lineas despues de las ubicaciones (deco)
            for (int j = 0; j < 2; j++) {
                //Lineas verticales
                for (int K = 0; K < mapa.length; K++) {
                    System.out.print("|             ");
                }
                //Fin derecha de las lineas (deco)
                System.out.print("|");
                System.out.println(" ");
            }
        }

        //Vorde Abajo (deco)
        for (int i = 0; i < mapa.length -1; i++) {
            System.out.print("+-------------");
        }
        //pico derecha (deco)
        System.out.print("+-------------+");
        System.out.println(" ");

        //SALIR

        accionesPosibles = new char[1];
        accionesPosibles[0] = 'z';
        char salir = MiEntradaSalida.leerCaracterAdmitido("Pulsa z para volver ", accionesPosibles);

    }
    //===========================================
    //===========================================

    //INTERACTUAR CON OBJETOS

    public static void InteractuarObjeto(String[][] mapa, char[] accionesPosibles, int[] posision){
        if (mapa[posision [1]] [posision [0]] == "estanterias") {
            System.out.println("Estas viendo la estanteria");
            System.out.println("En la estateria hay una cerveza");
            int res1 = MiEntradaSalida.leerCaracterAdmitido("¿La coges?" + "(Y/N)", accionesPosibles);

            if (res1 == 'y'){
                System.out.println("Has cogido la cerveza");
            }
            if (res1 == 'n'){
                System.out.println("Has dejado la cerveza en la estanteria");
            }


        }
        if (mapa[posision [1]] [posision [0]] == "caja"){
            System.out.println("Estas viendo una caja");
            System.out.println("En la caja hay una llave");
            System.out.println("¿La coges?");
            int res1 = MiEntradaSalida.leerCaracterAdmitido("¿La coges?" + "(Y/N)", accionesPosibles);
            if (res1 == 'y'){
                System.out.println("Has cogido la llave");
            }
            if (res1 == 'n'){
                System.out.println("Has dejado la llave en la caja");
            }
        }

        if (mapa[posision [1]] [posision [0]] == "bermudo"){
            System.out.println("Estas delante de Bermudito");
            System.out.println("Bermudito te esta pidiendo una cerveza ");
            int res1 = MiEntradaSalida.leerCaracterAdmitido("¿Se la das?" + "(Y/N)", accionesPosibles);
            if (res1 == 'y'){
                System.out.println("Le has dado una cerveza a Bermudito y te ha dejado pasar");
            }
            if (res1 == 'n'){
                System.out.println("Bermudito te ha mirado mal porque quiere su cerveza y te ha echado de ahi");
            }
        }
        if (mapa[posision [1]] [posision [0]] == "notas"){
            System.out.println("Estas delante de los examenes suspensos de Bermudito");
            int res1 = MiEntradaSalida.leerCaracterAdmitido("¿Los coges para verlos?" + "(Y/N)", accionesPosibles);
            if (res1 == 'y'){
                System.out.println("Has cogido los examenes");
            }
            if (res1 == 'n'){
                System.out.println("Has dejado los examenes");
            }
        }
        MiEntradaSalida.zParaContinuar("Z para continuar");
    }





    //===========================================
    //===========================================
    //INVENTARIO

}

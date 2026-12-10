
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
        char[] accionesPosibles = {'w', 'a' ,'s', 'd', 'm', 'ñ', 'e', 'y', 'n', 'f', 'i'};
        int[] posision = {1, 2};
        boolean abandonarPartida = false;
        boolean[][] explorado;
        String[] inventario = {"0", "0", "0", "0", "0"};
        explorado = new boolean[mapa.length][mapa.length];
        boolean bermudoFeliz = false;
        boolean ganar = false;

        //==============================================
        //==============================================

        do {
            //Bucle que se repite hasta que ganas o sales del juego

            //Salir si has ganado
            if (ganar == true) {break;}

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
                            if (mapa[posision[1]][posision[0]] != "bermudo" || bermudoFeliz == true) {
                                posision[0] = posision[0] + 1;
                                System.out.println("Te mueves a la derecha, posicion j es " + posision[0]);
                            } else {
                                System.out.println("Bermudo no te deja pasar, si le alegras el dia con un refrijerio alcoholico");
                                System.out.println("que causalmente puedes encontrar en este sotano alomejor si te deja");
                                MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                            }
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
                    Mapa.AbrirMapa(mapa,explorado, accionesPosibles, posision);
                    break;
                case 'ñ':
                    // Abrir mapa
                    abandonarPartida = true;
                    break;

                case 'e':
                    // Interactuar objeto
                    if (mapa[posision[1]][posision[0]] == "puerta") {
                        ganar = InteractuarObjeto(mapa, accionesPosibles, posision, inventario, bermudoFeliz, ganar);
                    } else {
                        bermudoFeliz = InteractuarObjeto(mapa, accionesPosibles, posision, inventario, bermudoFeliz, ganar);
                    }
                    break;

                case 'i':
                    // inventario
                    AbrirInventario(inventario);
                    break;
                default:
                    // Opción por si acaso entra otra letra
                    System.out.println("Acción no válida");
                    MiEntradaSalida.zParaContinuar("Pulsa z para continuar");
                    break;
            }

            //=====================================
            //=====================================

            //Terminar bucle si ganas o abandonas

        } while (abandonarPartida == false || ganar == true);

        if (abandonarPartida == true) {
            System.out.println("fin de la partida");
        } else {
            Textos.GanarPartida();
        }

    }

    //===========================================
    //===========================================

    //Inspeccionar CON OBJETOS

    public static boolean InteractuarObjeto(String[][] mapa, char[] accionesPosibles, int[] posision, String[] inventario, boolean bermudoFeliz, boolean ganar){

        if (mapa[posision [1]] [posision [0]] == "0") {
            System.out.println("Estas en el sotano de bermudo, deverias intentar escapar");
            System.out.println("Aqui no ves nada interesante");
        }

        if (mapa[posision [1]] [posision [0]] == "estanterias") {
            System.out.println("Estas viendo la estanteria");
            if (inventario[0] == "cerveza" || inventario[1] == "cerveza" ||inventario[2] == "cerveza" || inventario[3] == "cerveza" || inventario[4] == "cerveza") {
                System.out.println("ya cojiste la unica cerveza que havia, borracho");
            } else {
                System.out.println("En la estateria hay una cerveza");
                int res1 = MiEntradaSalida.leerCaracterAdmitido("¿La coges?" + "(Y/N)", accionesPosibles);

                if (res1 == 'y') {
                    System.out.println("Has cogido la cerveza");
                    AñadirItem(inventario, "cerveza");
                }
                if (res1 == 'n') {
                    System.out.println("Has dejado la cerveza en la estanteria");
                }
            }

        }
        if (mapa[posision [1]] [posision [0]] == "caja"){
            System.out.println("Estas viendo una caja");
            if (inventario[0] == "llave" || inventario[1] == "llave" ||inventario[2] == "llave" || inventario[3] == "llave" || inventario[4] == "llave") {
                System.out.println("Ya cojiste la llave, la caja esta vacia");
            } else {
                System.out.println("En la caja hay una llave");
                int res1 = MiEntradaSalida.leerCaracterAdmitido("¿La coges?" + "(Y/N)", accionesPosibles);
                if (res1 == 'y'){
                    System.out.println("Has cogido la llave");
                    AñadirItem(inventario, "llave");
                }
                if (res1 == 'n'){
                    System.out.println("Has dejado la llave en la caja");
                }
            }
        }

        if (mapa[posision [1]] [posision [0]] == "bermudo"){
            if (bermudoFeliz == true) {
                System.out.println("Estas delante de Bermudito");
                System.out.println("el ya te deja pasar, esta disfrutando su cerveza");
            } else {
                System.out.println("Estas delante de Bermudito");
                System.out.println("Bermudito te esta pidiendo una cerveza ");

                if (inventario[0] == "cerveza" || inventario[1] == "cerveza" ||inventario[2] == "cerveza" || inventario[3] == "cerveza" || inventario[4] == "cerveza") {
                    int res1 = MiEntradaSalida.leerCaracterAdmitido("¿Se la das?" + "(Y/N)", accionesPosibles);
                    if (res1 == 'y'){
                        System.out.println("Le has dado una cerveza a Bermudito y no parece seguir impidiendote el paso");
                        bermudoFeliz = true;
                        return bermudoFeliz;
                    }
                    if (res1 == 'n'){
                        System.out.println("Bermudito te ha mirado mal porque quiere su cerveza");
                    }
                } else {
                    System.out.println("Desafortunadamente no tienes cerveza, panchito");
                }
            }

        }
        if (mapa[posision [1]] [posision [0]] == "notas"){
            if (inventario[0] == "examenes" || inventario[1] == "examenes" ||inventario[2] == "examenes" || inventario[3] == "examenes" || inventario[4] == "examenes") {
                System.out.println("Ya tienes los examenes, no ahi nada aqui");
            } else {
                System.out.println("Estas delante de los examenes suspensos de Bermudito");
                int res1 = MiEntradaSalida.leerCaracterAdmitido("¿Los coges para verlos?" + "(Y/N)", accionesPosibles);
                if (res1 == 'y'){
                    System.out.println("Has cogido los examenes");
                    AñadirItem(inventario, "examenes");
                }
                if (res1 == 'n'){
                    System.out.println("Has dejado los examenes");
                }
            }

        }

        if (mapa[posision [1]] [posision [0]] == "escaleras"){
            System.out.println("estas en las escaleras, delante esta la puerta para escapar");
        }

        if (mapa[posision [1]] [posision [0]] == "puerta"){
            System.out.println("Esta puerta nesesita una llave para abrirse");
            if (inventario[0] == "llave" || inventario[1] == "llave" ||inventario[2] == "llave" || inventario[3] == "llave" || inventario[4] == "llave") {
                System.out.println("Tienes la llave");
                int res1 = MiEntradaSalida.leerCaracterAdmitido("¿Usas la llave para abrir la puerta?" + "(Y/N)", accionesPosibles);
                if (res1 == 'y'){
                    System.out.println("Abres la puerta y escapas");
                    ganar = true;
                    return ganar;
                }
                if (res1 == 'n'){
                    System.out.println("Porque no escaparias? bueno ok, sigues en el sotano");
                }
            } else {
                System.out.println("No tienes llave, deverias buscarla");
            }
        }

        MiEntradaSalida.zParaContinuar("Z para continuar");
        return bermudoFeliz;

    }

    //===========================================
    //===========================================
    //INVENTARIO

    public static void AbrirInventario(String[] inventario){

        //Defini variables pal inventario
        int itemSelec = 0;
        char opción = '0';
        char[] controlesInventario = {'a', 'd', 'z'};
        boolean salir = false;

        //Bucle hasta que salgas del inventario
        do {

            //Mostrar imagen
            Imagenes.inventarioImagenes(inventario, itemSelec);

            //Preguntar accion
            System.out.println("slot " + itemSelec);
            System.out.println("=============================");
            opción = MiEntradaSalida.leerCaracterAdmitido("Salir Z, mover entre items A y D", controlesInventario);

            //Resultados de la accion
            if (opción == 'z') {salir = true;}
            if (opción == 'a') {
                if (itemSelec == 0) {
                    itemSelec = 4;
                } else {
                itemSelec--;}
            }

            if (opción == 'd') {
                if (itemSelec == 4) {
                    itemSelec = 0;
                } else {
                    itemSelec++;}
                }

        } while (salir == false);

    }

    //===========================================
    //===========================================
    //Añadir items a inventario

    public static String[] AñadirItem(String[] inventario, String item){

        for (int i = 0; i < 5; i++) {
            if (inventario[i] == "0") {
                inventario[i] = item;
                break;
            }
        }

        return inventario;
    }

}

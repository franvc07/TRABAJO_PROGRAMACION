import java.util.Scanner;

public class MiEntradaSalida {

    //LEER CARACTER Admitido
    public static char leerCaracterAdmitido(String mensaje, char[] admitidos) {
        Scanner sc = new Scanner(System.in);
        char caracter = '@';
        boolean salir = false;

        do {
            System.out.printf("%s: ", mensaje);
            caracter = sc.next().toLowerCase().charAt(0);
            for (int i = 0; i < admitidos.length; i++) {
                if (admitidos[i] == caracter) {salir = true;}
            }
        } while (salir == false);
        return caracter;
    }

    //Pulsa z ParaContinuar
    public static void zParaContinuar(String mensaje) {
        Scanner sc = new Scanner(System.in);
        char caracter = '@';
        boolean salir = false;

        do {
            System.out.println("==========================");
            System.out.printf("%s: ", mensaje);
            System.out.println();
            System.out.println("==========================");
            caracter = sc.next().toLowerCase().charAt(0);
            if (caracter == 'z') {salir = true;}
        } while (salir == false);
    }


    //============================================================
    //MINIMAPA
    public static void Minimapa(String[][] mapa, int[] posisión) {

        for (int i = 0; i < 3; i++) {

            //Vorde arriba (deco)
            for (int j = 0; j < 3 -1; j++) {
                System.out.print("+-------------");
            }
            //pico derecha(deco)
            System.out.print("+-------------+");
            System.out.println(" ");

            //Lineas antes de las ubicaciones (deco)
            for (int j = 0; j < 2; j++) {
                //Lineas verticales
                for (int k = 0; k < 3; k++) {
                    System.out.print("|             ");
                }
                //Fin derecha de las lineas (deco)
                System.out.print("|");
                System.out.println(" ");
            }

            //UBICACIONES
            for (int j = 0; j < 3; j++) {

                if (i == 1 && j == 1) {
                    System.out.print("|      Tu     ");
                } else {
                    int filaActual = posisión[1] - 1 + i;
                    int colActual = posisión[0] - 1 + j;

                    // Revisar si se sale por arriba, abajo, izquierda o derecha
                    if (filaActual < 0 || filaActual >= mapa.length || colActual < 0 || colActual >= mapa[i].length) {
                        {System.out.print("| limite mapa ");}
                        continue;
                    }
                        if (mapa[posisión[1] - 1 + i][posisión[0] - 1 + j] == "0") {System.out.print("|  explorado  ");}
                        if (mapa[posisión[1] - 1 + i][posisión[0] - 1 + j] == "pared") {System.out.print("|    pared    ");}
                        if (mapa[posisión[1] - 1 + i][posisión[0] - 1 + j] == "estanterias") {System.out.print("| estanterias ");}
                        if (mapa[posisión[1] - 1 + i][posisión[0] - 1 + j] == "escaleras") {System.out.print("|  escaleras  ");}
                        if (mapa[posisión[1] - 1 + i][posisión[0] - 1 + j] == "bermudo") {System.out.print("|    bermudo  ");}
                        if (mapa[posisión[1] - 1 + i][posisión[0] - 1 + j] == "notas") {System.out.print("|    notas    ");}
                        if (mapa[posisión[1] - 1 + i][posisión[0] - 1 + j] == "puerta") {System.out.print("|     puerta  ");}
                        if (mapa[posisión[1] - 1 + i][posisión[0] - 1 + j] == "caja") {System.out.print("|      caja   ");}

                }
            }

            //Fin derecha de las lineas (deco)
            System.out.print("|");
            System.out.println(" ");

            //Lineas despues de las ubicaciones (deco)
            for (int j = 0; j < 2; j++) {
                //Lineas verticales
                for (int K = 0; K < 3; K++) {
                    System.out.print("|             ");
                }
                //Fin derecha de las lineas (deco)
                System.out.print("|");
                System.out.println(" ");
            }
        }

        //Vorde Abajo (deco)
        for (int i = 0; i < 3 -1; i++) {
            System.out.print("+-------------");
        }
        //pico derecha (deco)
        System.out.print("+-------------+");
        System.out.println(" ");

    }

}

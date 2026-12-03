import java.util.Scanner;

public class Textos {


    //====================================INICIA TURNO===========================================

    public static char TextoInicial(String[][] mapa, char[] accionesPosibles, int[] posision, char accionPrincipalTurno) {
        //limpiar
        for (int i = 0; i < 20; i++) {
            System.out.println();
        }

        //Margen entre minimapa
        for (int i = 0; i < 5; i++) {
            System.out.println();
        }

        //Mandar minimapa
        Mapa.Minimapa(mapa, posision);

        //Unicacion
        System.out.println("=========ENTORNO=========");
        System.out.println("Estas en " + mapa[posision[1]][posision[0]]);
        System.out.println();

        //Textos de acciones
        System.out.println("=========ACCIONES=========");
        System.out.println("-moverte: WASD");
        System.out.println("-Mapa: m");
        System.out.println("-coger: f");
        System.out.println("-Inspeccionar: e");
        System.out.println("-Abrir inventario: i");
        System.out.println("-abandonar partida: ñ");
        System.out.println();
        accionPrincipalTurno = MiEntradaSalida.leerCaracterAdmitido("elije acción", accionesPosibles);
        return accionPrincipalTurno;
    }

    //================================descripciones OBJETOS========================================
    //dESCRIPCION LLAVE






    //Descripcion puerta




    //=================================Descripciones casillas========================================




}

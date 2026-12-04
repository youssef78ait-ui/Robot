package org.iesalandalus.programacion.robot.modelo.vista;
import org.iesalandalus.programacion.robot.modelo.ControladorRobot;
import org.iesalandalus.programacion.robot.modelo.Coordenada;
import org.iesalandalus.programacion.robot.modelo.Orientacion;
import org.iesalandalus.programacion.robot.modelo.Zona;
import org.iesalandalus.programacion.utilidades.Entrada;

public class Consola {

    private Consola() {
    }

    public static void mostrarMenuPrincipal() {
        System.out.println("----- MENÚ PRINCIPAL -----");
        System.out.println("1. Controlar un robot por defecto.");
        System.out.println("2. Controlar un robot indicando su zona.");
        System.out.println("3. Controlar un robot indicando su zona y orientación.");
        System.out.println("4. Controlar un robot indicando su zona, orientación y coordenada inicial.");
        System.out.println("5. Ejecutar comando.");
        System.out.println("6. Salir.");
    }

    public static int elegirOpcion() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            System.out.print("Elige una opción (1-6): ");
            opcion = Entrada.entero();
        } while (opcion < 1 || opcion > 6);
        return opcion;
    }

    public static Zona elegirZona() {
        Zona zona = null;
        do {
            System.out.print("Introduce el ancho de la zona (" + Zona.ANCHO_MINIMO + "-" + Zona.ANCHO_MAXIMO + "): ");
            int ancho = Entrada.entero();
            System.out.print("Introduce el alto de la zona (" + Zona.ALTO_MINIMO + "-" + Zona.ALTO_MAXIMO + "): ");
            int alto = Entrada.entero();
            try {
                zona = new Zona(ancho, alto);
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (zona == null);
        return zona;
    }

    public static void mostrarMenuOrientacion() {
        System.out.println("----- ORIENTACIONES -----");
        for (Orientacion orientacion : Orientacion.values()) {
            System.out.println((orientacion.ordinal() + 1) + ". " + orientacion);
        }
    }

    public static Orientacion elegirOrientacion() {
        int opcion;
        do {
            mostrarMenuOrientacion();
            System.out.print("Elige una orientación (1-" + Orientacion.values().length + "): ");
            opcion = Entrada.entero();
        } while (opcion < 1 || opcion > Orientacion.values().length);
        return Orientacion.values()[opcion - 1];
    }

    public static Coordenada elegirCoordenada() {
        System.out.print("Introduce la componente X de la coordenada: ");
        int x = Entrada.entero();
        System.out.print("Introduce la componente Y de la coordenada: ");
        int y = Entrada.entero();
        return new Coordenada(x, y);
    }

    public static char elegirComando() {
        System.out.print("Elige el comando a ejecutar (A: avanzar, D: girar a la derecha, I: girar a la izquierda): ");
        return Entrada.caracter();
    }

    public static void mostrarRobot(ControladorRobot controladorRobot) {
        if (controladorRobot == null) {
            System.out.println("No hay ningún robot creado: el controlador es nulo.");
        } else {
            System.out.println(controladorRobot.getRobot());
        }
    }

    public static void despedirse() {
        System.out.println("¡Hasta pronto!");
    }

}
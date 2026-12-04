package org.iesalandalus.programacion.robot.modelo.vista;

import org.iesalandalus.programacion.robot.modelo.ControladorRobot;
import org.iesalandalus.programacion.robot.modelo.Coordenada;
import org.iesalandalus.programacion.robot.modelo.Orientacion;
import org.iesalandalus.programacion.robot.modelo.Robot;
import org.iesalandalus.programacion.robot.modelo.RobotExcepcion;
import org.iesalandalus.programacion.robot.modelo.Zona;

public class Main {

    private static final int SALIR = 6;

    private static ControladorRobot controladorRobot;

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> controlarRobotDefecto();
            case 2 -> controlarRobotZona();
            case 3 -> controlarRobotZonaOrientacion();
            case 4 -> controlarRobotZonaOrientacionCoordenada();
            case 5 -> ejecutarComando();
            case SALIR -> Consola.despedirse();
            default -> System.out.println("Opción no válida.");
        }
    }

    private static void controlarRobotDefecto() {
        controladorRobot = new ControladorRobot(new Robot());
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZona() {
        Zona zona = Consola.elegirZona();
        controladorRobot = new ControladorRobot(new Robot(zona));
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZonaOrientacion() {
        Zona zona = Consola.elegirZona();
        Orientacion orientacion = Consola.elegirOrientacion();
        controladorRobot = new ControladorRobot(new Robot(zona, orientacion));
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZonaOrientacionCoordenada() {
        Zona zona = Consola.elegirZona();
        Orientacion orientacion = Consola.elegirOrientacion();
        Coordenada coordenada = Consola.elegirCoordenada();
        try {
            controladorRobot = new ControladorRobot(new Robot(zona, orientacion, coordenada));
            Consola.mostrarRobot(controladorRobot);
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void ejecutarComando() {
        if (controladorRobot == null) {
            Consola.mostrarRobot(controladorRobot);
            return;
        }
        char comando = Consola.elegirComando();
        try {
            controladorRobot.ejecutar(comando);
        } catch (RobotExcepcion e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        Consola.mostrarRobot(controladorRobot);
    }

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = Consola.elegirOpcion();
            ejecutarOpcion(opcion);
        } while (opcion != SALIR);
    }

}
package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class ControladorRobot {

    // No puede ser final: @InjectMocks de Mockito sustituye este campo por un mock
    private Robot robot;

    public ControladorRobot(Robot robot) {
        Objects.requireNonNull(robot, "El robot no puede ser nulo.");
        this.robot = new Robot(robot); // copia: evita el aliasing
    }

    public Robot getRobot() {
        return new Robot(robot); // copia: evita el aliasing
    }

    public void ejecutar(char comando) throws RobotExcepcion {
        switch (comando) {
            case 'a', 'A' -> robot.avanzar();
            case 'd', 'D' -> robot.girarALaDerecha();
            case 'i', 'I' -> robot.girarALaIzquierda();
            default -> throw new RobotExcepcion("Comando desconocido.");
        }
    }

}
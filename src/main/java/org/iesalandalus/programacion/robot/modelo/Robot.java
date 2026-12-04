package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class Robot {

    private Zona zona;
    private Orientacion orientacion;
    private Coordenada coordenada;

    public Robot() {
        this(new Zona());
    }

    public Robot(Zona zona) {
        this(zona, Orientacion.NORTE);
    }

    public Robot(Zona zona, Orientacion orientacion) {
        setZona(zona);
        setOrientacion(orientacion);
        setCoordenada(this.zona.getCentro());
    }

    public Robot(Zona zona, Orientacion orientacion, Coordenada coordenada) {
        setZona(zona);
        setOrientacion(orientacion);
        setCoordenada(coordenada);
    }

    public Robot(Robot robot) {
        Objects.requireNonNull(robot, "El robot no puede ser nulo.");
        zona = robot.zona;
        orientacion = robot.orientacion;
        coordenada = robot.coordenada;
    }

    public Zona getZona() {
        return zona;
    }

    private void setZona(Zona zona) {
        this.zona = Objects.requireNonNull(zona, "La zona no puede ser nula.");
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }

    private void setOrientacion(Orientacion orientacion) {
        this.orientacion = Objects.requireNonNull(orientacion, "La orientación no puede ser nula.");
    }

    public Coordenada getCoordenada() {
        return coordenada;
    }

    private void setCoordenada(Coordenada coordenada) {
        Objects.requireNonNull(coordenada, "La coordenada no puede ser nula.");
        if (!zona.pertenece(coordenada)) {
            throw new IllegalArgumentException("La coordenada no pertenece a la zona.");
        }
        this.coordenada = coordenada;
    }

    public void avanzar() throws RobotExcepcion {
        int x = coordenada.x();
        int y = coordenada.y();
        switch (orientacion) {
            case NORTE -> y++;
            case NORESTE -> { x++; y++; }
            case ESTE -> x++;
            case SURESTE -> { x++; y--; }
            case SUR -> y--;
            case SUROESTE -> { x--; y--; }
            case OESTE -> x--;
            case NOROESTE -> { x--; y++; }
        }
        Coordenada nueva = new Coordenada(x, y);
        if (!zona.pertenece(nueva)) {
            throw new RobotExcepcion("No se puede avanzar, ya que se sale de la zona.");
        }
        coordenada = nueva;
    }

    public void girarALaDerecha() {
        Orientacion[] valores = Orientacion.values();
        orientacion = valores[(orientacion.ordinal() + 1) % valores.length];
    }

    public void girarALaIzquierda() {
        Orientacion[] valores = Orientacion.values();
        orientacion = valores[(orientacion.ordinal() + valores.length - 1) % valores.length];
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Robot robot)) return false;
        return Objects.equals(zona, robot.zona)
                && orientacion == robot.orientacion
                && Objects.equals(coordenada, robot.coordenada);
    }

    @Override
    public int hashCode() {
        return Objects.hash(zona, orientacion, coordenada);
    }

    @Override
    public String toString() {
        return String.format("zona=%s, orientación=%s, coordenada=%s", zona, orientacion, coordenada);
    }

}
package Servicio;

import Models.Conductor;
import Models.Pasajero;
import javax.swing.JOptionPane;

public class Servicio_Transporte {
    private Conductor[] conductores;
    private Pasajero[] pasajeros;
    private int totalConductores;
    private int totalPasajeros;

    public Servicio_Transporte() {
        this.conductores = new Conductor[10];
        this.pasajeros = new Pasajero[10];
        this.totalConductores = 0;
        this.totalPasajeros = 0;
    }

    public void registrarConductor(Conductor c) {
        if (totalConductores < conductores.length) {
            conductores[totalConductores] = c;
            totalConductores++;
            c.registrarse();
            JOptionPane.showMessageDialog(null, "Conductor " + c.getNombre() + " registrado.");
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden registrar más conductores (límite: 10)");
        }
    }

    public void registrarPasajero(Pasajero p) {
        if (totalPasajeros < pasajeros.length) {
            pasajeros[totalPasajeros] = p;
            totalPasajeros++;
            p.registrarse();
            JOptionPane.showMessageDialog(null, "Pasajero " + p.getNombre() + " registrado.");
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden registrar más pasajeros (límite: 10)");
        }
    }

    public Conductor buscarConductorDisponible() {
        for (int i = 0; i < totalConductores; i++) {
            if (conductores[i].isDisponible()) {
                JOptionPane.showMessageDialog(null, "Conductor disponible: " + conductores[i].getNombre());
                return conductores[i];
            }
        }

        JOptionPane.showMessageDialog(null, "No hay conductores disponibles.");
        return null;
    }

    public void mostrarConductores() {
        String mensaje = "\n=== CONDUCTORES REGISTRADOS ===\n";

        if (totalConductores == 0) {
            mensaje += "No hay conductores.";
        } else {
            for (int i = 0; i < totalConductores; i++) {
                Conductor c = conductores[i];
                mensaje += "- " + c.getNombre() + " | Calificación: " + c.getCalificacion()
                        + " | Disponible: " + (c.isDisponible() ? "Sí" : "No") + "\n";
            }
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }

    public void mostrarPasajeros() {
        String mensaje = "\n=== PASAJEROS REGISTRADOS ===\n";

        if (totalPasajeros == 0) {
            mensaje += "No hay pasajeros.";
        } else {
            for (int i = 0; i < totalPasajeros; i++) {
                mensaje += "- " + pasajeros[i].getNombre() + " | Calificación: " + pasajeros[i].getCalificacion() + "\n";
            }
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }

    public Conductor[] getConductores() { return conductores; }
    public Pasajero[] getPasajeros()   { return pasajeros; }
    public int getTotalConductores()   { return totalConductores; }
    public int getTotalPasajeros()     { return totalPasajeros; }
}
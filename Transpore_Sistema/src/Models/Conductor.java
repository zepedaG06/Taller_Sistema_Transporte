package Models;

import Viajes.Viaje;
import javax.swing.JOptionPane;

public class Conductor extends Persona {
    private String licencia;
    private double calificacion;
    private boolean disponible;
    private Vehiculo vehiculo;

    public Conductor(String id, String nombre, String telefono, String email,
                     String licencia, Vehiculo vehiculo) {
        super(id, nombre, telefono, email);
        this.licencia = licencia;
        this.calificacion = 5.0;
        this.disponible = true;
        this.vehiculo = vehiculo;
    }

    public void aceptarViaje(Viaje viaje) {
        if (!disponible) {
            JOptionPane.showMessageDialog(null, getNombre() + " no está disponible.");
            return;
        }

        viaje.asignarConductor(this);
        viaje.cambiarEstado("aceptado");
        this.disponible = false;

        JOptionPane.showMessageDialog(null, getNombre() + " aceptó el viaje " + viaje.getId());
    }

    public void iniciarViaje(Viaje viaje) {
        viaje.iniciar();
    }

    public void finalizarViaje(Viaje viaje) {
        viaje.finalizar();
        this.disponible = true;
        JOptionPane.showMessageDialog(null, getNombre() + " ahora está disponible.");
    }

    public void recibirCalificacion(double nuevaCalificacion) {
        this.calificacion = (this.calificacion + nuevaCalificacion) / 2;
        JOptionPane.showMessageDialog(null, getNombre() + " nueva calificación: " + this.calificacion);
    }

    public String getLicencia()      { return licencia; }
    public double getCalificacion()  { return calificacion; }
    public boolean isDisponible()    { return disponible; }
    public Vehiculo getVehiculo()    { return vehiculo; }
}
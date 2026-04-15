package Models;

import Viajes.Viaje;
import javax.swing.JOptionPane;

public class Pasajero extends Persona {
    private static int contadorGlobal = 0;  // Para generar IDs automáticos
    private double calificacion;
    private String metodoPago;
    private Viaje[] historialViajes;
    private int contadorViajes;

    public Pasajero(String nombre, String apellido, String telefono, String metodoPago) {

        super(generarId(), nombre + " " + apellido, telefono, generarEmail(nombre, apellido));
        this.calificacion = 5.0;
        this.metodoPago = metodoPago;
        this.historialViajes = new Viaje[10];
        this.contadorViajes = 0;
    }

    // Método para generar ID automático
    private static String generarId() {
        contadorGlobal++;
        return String.format("P-%03d", contadorGlobal);
    }

    // Método para generar email automático
    private static String generarEmail(String nombre, String apellido) {
        return nombre.toLowerCase() + "." + apellido.toLowerCase() + "@mail.com";
    }

    public Viaje solicitarViaje(String origen, String destino, double distanciaKm) {
        Viaje nuevoViaje = new Viaje(origen, destino, this, distanciaKm);

        if (contadorViajes < historialViajes.length) {
            historialViajes[contadorViajes] = nuevoViaje;
            contadorViajes++;
        } else {
            JOptionPane.showMessageDialog(null, "No se puede guardar más viajes (límite: 10)");
        }

        JOptionPane.showMessageDialog(null, "Viaje solicitado: " + origen + " → " + destino);
        return nuevoViaje;
    }

    public void cancelarViaje(Viaje viaje) {
        viaje.cancelar();
    }

    public void calificarConductor(Conductor conductor, double puntuacion) {
        conductor.recibirCalificacion(puntuacion);
        JOptionPane.showMessageDialog(null, "Calificaste a " + conductor.getNombre() + " con " + puntuacion);
    }

    public void verHistorial() {
        String mensaje = "\n=== Historial de viajes de " + getNombre() + " ===\n";

        if (contadorViajes == 0) {
            mensaje += "No has realizado ningún viaje aún.";
        } else {
            for (int i = 0; i < contadorViajes; i++) {
                Viaje v = historialViajes[i];
                mensaje += (i+1) + ". ID: " + v.getId() + "\n";
                mensaje += "   Ruta: " + v.getOrigen() + " → " + v.getDestino() + "\n";
                mensaje += "   Tarifa: $" + (int) v.getTarifa() + "\n";
                mensaje += "   Estado: " + v.getEstado() + "\n";
                mensaje += "   --------------------\n";
            }
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }

    public double getCalificacion()  { return calificacion; }
    public String getMetodoPago()    { return metodoPago; }
    public int getCantidadViajes()   { return contadorViajes; }
}
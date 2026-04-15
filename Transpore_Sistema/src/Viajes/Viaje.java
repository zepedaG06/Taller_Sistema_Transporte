package Viajes;

import Models.Pasajero;
import Models.Conductor;
import Servicio.Pago;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class Viaje {
    private static final double TARIFA_POR_KM = 1500.0;

    private String id;
    private String origen;
    private String destino;
    private double distanciaKm;
    private double tarifa;
    private String estado;
    private LocalDateTime fechaHora;
    private Pasajero pasajero;
    private Conductor conductor;

    public Viaje(String origen, String destino, Pasajero pasajero, double distanciaKm) {
        String horaActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
        this.id = "V-" + horaActual;
        this.origen = origen;
        this.destino = destino;
        this.pasajero = pasajero;
        this.distanciaKm = distanciaKm;
        this.tarifa = distanciaKm * TARIFA_POR_KM;
        this.estado = "pendiente";
        this.fechaHora = LocalDateTime.now();
        this.conductor = null;
    }

    public void iniciar() {
        if (estado.equals("aceptado")) {
            this.estado = "en_curso";
            JOptionPane.showMessageDialog(null, "Viaje " + id + " iniciado. ¡Buen viaje!");
        } else {
            JOptionPane.showMessageDialog(null, "No se puede iniciar. Estado: " + estado);
        }
    }

    public Pago finalizar() {
        if (estado.equals("en_curso")) {
            this.estado = "completado";
            JOptionPane.showMessageDialog(null, "Viaje " + id + " finalizado.");

            Pago pago = new Pago(tarifa, pasajero.getMetodoPago(), this);
            pago.procesarPago();
            return pago;
        } else {
            JOptionPane.showMessageDialog(null, "No se puede finalizar. El viaje no está en curso.");
            return null;
        }
    }

    public void cancelar() {
        if (!estado.equals("completado")) {
            this.estado = "cancelado";
            JOptionPane.showMessageDialog(null, "Viaje " + id + " cancelado.");
        } else {
            JOptionPane.showMessageDialog(null, "No se puede cancelar un viaje completado.");
        }
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void asignarConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    public String getId()        { return id; }
    public String getOrigen()    { return origen; }
    public String getDestino()   { return destino; }
    public double getTarifa()    { return tarifa; }
    public String getEstado()    { return estado; }
    public Pasajero getPasajero()  { return pasajero; }
    public Conductor getConductor() { return conductor; }
}
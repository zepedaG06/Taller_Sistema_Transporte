package Servicio;

import Viajes.Viaje;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class Pago {
    private String id;
    private double monto;
    private String metodo;
    private String estado;
    private LocalDateTime fecha;
    private Viaje viaje;

    public Pago(double monto, String metodo, Viaje viaje) {
        String horaActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
        this.id = "P-" + horaActual;
        this.monto = monto;
        this.metodo = metodo;
        this.viaje = viaje;
        this.estado = "pendiente";
        this.fecha = LocalDateTime.now();
    }

    public void procesarPago() {
        this.estado = "completado";
        JOptionPane.showMessageDialog(null, "Pago de $" + (int) monto + " procesado con " + metodo + ".");
        mostrarRecibo();
    }

    private void mostrarRecibo() {
        String recibo = "\n╔════════════════════════════════╗\n";
        recibo += "║         RECIBO DE PAGO         ║\n";
        recibo += "╠════════════════════════════════╣\n";
        recibo += "║ ID: " + id + "\n";
        recibo += "║ Pasajero: " + viaje.getPasajero().getNombre() + "\n";
        recibo += "║ Ruta: " + viaje.getOrigen() + " → " + viaje.getDestino() + "\n";
        recibo += "║ Monto: $" + (int) monto + "\n";
        recibo += "║ Método: " + metodo + "\n";
        recibo += "║ Estado: " + estado + "\n";
        recibo += "╚════════════════════════════════╝";

        JOptionPane.showMessageDialog(null, recibo);
    }

    public void reembolsar() {
        if (estado.equals("completado")) {
            this.estado = "reembolsado";
            JOptionPane.showMessageDialog(null, "Reembolso de $" + (int) monto + " procesado.");
        }
    }

    public String getId()     { return id; }
    public double getMonto()  { return monto; }
    public String getEstado() { return estado; }
}
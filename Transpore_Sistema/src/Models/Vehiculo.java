package Models;

import javax.swing.JOptionPane;

public class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private String estado;

    public Vehiculo(String placa, String marca, String modelo, int anio) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.estado = "disponible";
    }

    public String verificarEstado() {
        return estado;
    }

    public void cambiarEstado(String nuevoEstado) {
        if (nuevoEstado.equals("disponible") ||
                nuevoEstado.equals("en_viaje") ||
                nuevoEstado.equals("mantenimiento")) {
            this.estado = nuevoEstado;
            JOptionPane.showMessageDialog(null, "Vehículo " + placa + " ahora está: " + nuevoEstado);
        }
    }

    public void mostrarInfo() {
        JOptionPane.showMessageDialog(null, marca + " " + modelo + " (" + anio + ") - Placa: " + placa);
    }

    public String getPlaca()  { return placa; }
    public String getMarca()  { return marca; }
    public String getModelo() { return modelo; }
    public int getAnio()      { return anio; }
    public String getEstado() { return estado; }

    public String toString() {
        return marca + " " + modelo + " (" + placa + ")";
    }
}
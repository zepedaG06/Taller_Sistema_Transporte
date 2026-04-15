package Models;

import javax.swing.JOptionPane;

public abstract class Persona {
    private String id;
    private String nombre;
    private String telefono;
    private String email;

    public Persona(String id, String nombre, String telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    public void registrarse() {
        JOptionPane.showMessageDialog(null, nombre + " se ha registrado en el sistema.");
    }

    public void actualizarTelefono(String nuevoTelefono) {
        this.telefono = nuevoTelefono;
        JOptionPane.showMessageDialog(null, "Teléfono actualizado: " + nuevoTelefono);
    }

    public void actualizarEmail(String nuevoEmail) {
        this.email = nuevoEmail;
        JOptionPane.showMessageDialog(null, "Email actualizado: " + nuevoEmail);
    }

    public String getId()       { return id; }
    public String getNombre()   { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail()    { return email; }
}
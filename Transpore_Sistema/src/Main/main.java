package Main;

import Models.Conductor;
import Models.Pasajero;
import Models.Vehiculo;
import Servicio.Servicio_Transporte;
import Viajes.Viaje;
import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null, "--- BIENVENIDO AL SISTEMA DE TRANSPORTE ---");

        Servicio_Transporte servicio = new Servicio_Transporte();


        Vehiculo miAuto = new Vehiculo("ABC-123", "Toyota", "Corolla", 2022);

        Conductor conductor = new Conductor(
                "C01", "Carlos Ruiz", "3001234567", "carlos@mail.com", "LIC-9988", miAuto
        );


        JOptionPane.showMessageDialog(null, "--- REGISTRO DE PASAJERO ---");

        String nombre = JOptionPane.showInputDialog("Ingrese un nombre:");
        String apellido = JOptionPane.showInputDialog("Ingrese un apellido:");
        String telefono = JOptionPane.showInputDialog("Ingrese su número de teléfono:");

        String[] metodosPago = {"tarjeta", "efectivo"};
        String metodoPago = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione su método de pago:",
                "Método de Pago",
                JOptionPane.QUESTION_MESSAGE,
                null,
                metodosPago,
                metodosPago[0]
        );

        Pasajero pasajero = new Pasajero(nombre, apellido, telefono, metodoPago);


        JOptionPane.showMessageDialog(null,
                "Pasajero registrado con éxito!\n" +
                        "ID: " + pasajero.getId() + "\n" +
                        "Nombre: " + pasajero.getNombre() + "\n" +
                        "Email: " + pasajero.getEmail() + "\n" +
                        "Teléfono: " + pasajero.getTelefono() + "\n" +
                        "Método de pago: " + pasajero.getMetodoPago()
        );


        servicio.registrarConductor(conductor);
        servicio.registrarPasajero(pasajero);


        String origen = JOptionPane.showInputDialog("Ingrese el origen del viaje:");
        String destino = JOptionPane.showInputDialog("Ingrese el destino del viaje:");
        String distanciaStr = JOptionPane.showInputDialog("Ingrese la distancia en kilómetros:");
        double distancia = Double.parseDouble(distanciaStr);

        Viaje miViaje = pasajero.solicitarViaje(origen, destino, distancia);


        Conductor disponible = servicio.buscarConductorDisponible();

        if (disponible != null) {
            disponible.aceptarViaje(miViaje);
            disponible.iniciarViaje(miViaje);
            disponible.finalizarViaje(miViaje);

            String calificacionStr = JOptionPane.showInputDialog("Califique al conductor (1.0 a 5.0):");
            double calificacion = Double.parseDouble(calificacionStr);
            pasajero.calificarConductor(disponible, calificacion);
        }


        pasajero.verHistorial();

        JOptionPane.showMessageDialog(null, "=== PROGRAMA FINALIZADO ===");
    }
}
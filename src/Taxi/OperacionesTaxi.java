/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Taxi;

/**
 *
 * @author ALAN
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OperacionesTaxi {

    List<Cliente> listaCliente = new ArrayList<>();
    List<Conductor> listaConductor = new ArrayList<>();
    List<Vehiculo> listaVehiculo = new ArrayList<>();
    List<Viaje> listaViaje = new ArrayList<>();
    List<Pago> listaPago = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    // ================= REGISTRAR PERSONA =================
    public void registrarPersona() {

        int opcion;

        Cliente cl = new Cliente();
        Conductor con = new Conductor();

        System.out.println("1. CLIENTE");
        System.out.println("2. CONDUCTOR");
        System.out.println("SELECCIONE UNA OPCION:");
        opcion = sc.nextInt();

        switch (opcion) {

            case 1:

                sc.nextLine();

                cl.registrar();

                int sw = 0;

                for (Cliente sa : listaCliente) {

                    if (sa.getTelefono() == cl.getTelefono() && sa.getCarnet() == cl.getCarnet()) {

                        sw = 1;

                        break;
                    }
                }

                if (sw == 0) {
                    System.out.println("");
                } else {

                    listaCliente.add(cl);

                    System.out.println("CLIENTE REGISTRADO");

                }

                break;

            case 2:
                sc.nextLine();
                con.registrar();

                int s = 0;

                for (Conductor co : listaConductor) {

                    if (co.getCarnet() == con.getCarnet() && co.getLicencia().equalsIgnoreCase(con.getLicencia()) && co.getTelefono() == con.getTelefono()) {
                        s = 1;

                        System.out.println("======= CONDUCTOR YA REGISTRADO =======");

                        break;
                    }
                }

                if (s == 0) {

                    listaConductor.add(con);

                    System.out.println("CONDUCTOR REGISTRADO");
                }
                break;

            default:

                System.out.println("OPCION INVALIDA");
        }

    }

    // ================= MOSTRAR CLIENTES =================
    public void mostrarClientes() {

        if (!listaCliente.isEmpty()) {

            for (Cliente c : listaCliente) {

                c.mostrar();
                System.out.println("--------------------");
            }

        } else {

            System.out.println("NO EXISTEN CLIENTES");
        }

    }

    // ================= MOSTRAR CONDUCTORES =================
    public void mostrarConductores() {

        if (!listaConductor.isEmpty()) {

            for (Conductor con : listaConductor) {

                con.mostrar();
                System.out.println("--------------------");
            }

        } else {

            System.out.println("NO EXISTEN CONDUCTORES");
        }

    }

    // ================= MOSTRAR DISPONIBLES =================
    public void mostrarConductoresDisponibles() {

        int sw = 0;

        for (Conductor con : listaConductor) {

            if (con.getEstado().equalsIgnoreCase("Disponible")) {

                con.mostrar();

                System.out.println("--------------------");

                sw = 1;
            }

        }

        if (sw == 0) {

            System.out.println("NO EXISTEN CONDUCTORES DISPONIBLES");
        }

    }

    // ================= REGISTRAR VEHICULO =================
    public void registrarVehiculo() {

        int opcion;

        TaxiNormal tn = new TaxiNormal();
        TaxiVip tv = new TaxiVip();

        System.out.println("1. TAXI NORMAL");
        System.out.println("2. TAXI VIP");
        System.out.println("SELECCIONE TIPO DE TAXI:");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                tn.registrar();
                listaVehiculo.add(tn);

                System.out.println("TAXI NORMAL REGISTRADO");
                break;
            case 2:
                tv.registrar();
                listaVehiculo.add(tv);

                System.out.println("TAXI VIP REGISTRADO");
                break;
            default:

                System.out.println("TIPO INVALIDO");
        }
    }

    // ================= MOSTRAR VEHICULOS =================
    public void mostrarVehiculos() {
        if (!listaVehiculo.isEmpty()) {
            for (Vehiculo v : listaVehiculo) {
                v.mostrar();
                System.out.println("--------------------");
            }
        } else {

            System.out.println("NO EXISTEN VEHICULOS");
        }

    }

    // ================= PEDIR TAXI =================
    public void pedirTaxi() {

        String nombre;
        String direccion;
        String conductorSeleccionado;
        int sw = 0;
        int ex = 0;
        System.out.println("DIGITE SU NOMBRE:");
        nombre = sc.nextLine();
        System.out.println("DIGITE SU DIRECCION:");
        direccion = sc.nextLine();
        if (!listaCliente.isEmpty()) {

            for (Cliente c : listaCliente) {
                if (c.getNombre().equalsIgnoreCase(nombre) && c.getDireccion().equalsIgnoreCase(direccion)) {

                    sw = 1;

                    System.out.println("CLIENTE ENCONTRADO");

                    // MOSTRAR SOLO DISPONIBLES
                    System.out.println("=== CONDUCTORES DISPONIBLES ===");

                    for (Conductor con : listaConductor) {

                        if (con.getEstado().equalsIgnoreCase("Disponible")) {

                            con.mostrar();

                            System.out.println("--------------------");
                        }

                    }

                    System.out.println("DIGITE EL NOMBRE DEL CONDUCTOR:");
                    conductorSeleccionado = sc.nextLine();

                    for (Conductor con : listaConductor) {

                        if (con.getNombre().equalsIgnoreCase(conductorSeleccionado)&& con.getEstado().equalsIgnoreCase("Disponible")) {
                            ex = 1;
                            // CAMBIAR A OCUPADO
                            con.aceptarViaje();

                            System.out.println("CONDUCTOR DESIGNADO");
                            System.out.println("EL CONDUCTOR " + conductorSeleccionado + " ESTA EN CAMINO");
                        }
                    }
                    if (sw == 0) {
                        System.out.println("CONDUCTOR NO DISPONIBLE");
                    }
                }
            }
            if (ex == 0) {
                System.out.println("CLIENTE NO REGISTRADO");
            }
        } else {
            System.out.println("NO EXISTEN CLIENTES");
        }
    }

    // ================= FINALIZAR VIAJE =================
    public void finalizarViaje() {
        String nombreConductor;
        int sw = 0;
        if (!listaConductor.isEmpty()) {
            sc.nextLine();
            System.out.println("DIGITE NOMBRE DEL CONDUCTOR:");
            nombreConductor = sc.nextLine();
            for (Conductor con : listaConductor) {
                if (con.getNombre().equalsIgnoreCase(nombreConductor)) {
                    sw = 1;
                    con.finalizarViaje();
                }
            }
            if (sw == 0) {
                System.out.println("CONDUCTOR NO ENCONTRADO");
            }

        }

    }

    // ================= REGISTRAR VIAJE =================
    public void registrarViaje() {
        Viaje v = new Viaje();
        v.registrarViaje();
        listaViaje.add(v);
        System.out.println("VIAJE REGISTRADO");
    }

    // ================= MOSTRAR VIAJES =================
    public void mostrarViajes() {
        if (!listaViaje.isEmpty()) {
            for (Viaje v : listaViaje) {
                v.mostrar();
                System.out.println("--------------------");
            }
        } else {
            System.out.println("NO EXISTEN VIAJES");
        }
    }

    // ================= REGISTRAR PAGO =================
    public void registrarPago() {
        Pago p = new Pago();
        p.realizarPago();
        listaPago.add(p);
        System.out.println("PAGO REGISTRADO");
    }

    // ================= MOSTRAR PAGOS =================
    public void mostrarPagos() {
        if (!listaPago.isEmpty()) {
            for (Pago p : listaPago) {
                p.mostrar();
                System.out.println("--------------------");
            }
        } else {
            System.out.println("NO EXISTEN PAGOS");
        }
    }
}

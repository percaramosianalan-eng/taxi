/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Taxi;

import java.util.Scanner;

/**
 *
 * @author ALAN
 */
public class PrincipalTaxi {

    public static void main(String[] args) {
        OperacionesTaxi obj = new OperacionesTaxi();
        int opc;
        boolean continuar = true;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("MENU");
            System.out.println("1.REGISTRAR CLIENTE/CONDUCTOR");
            System.out.println("2.MOSTRAR CLIENTES");
            System.out.println("3.MOSTRAR CONDUCTORES");
            System.out.println("4.MOSTRAR DISPONIBLES");
            System.out.println("5.REGISTRAR VEHICULO");
            System.out.println("6.MOSTRAR VEHICULOS");
            System.out.println("7.PEDIR TAXI");
            System.out.println("8.FINALIZAR VIAJE");
            System.out.println("9.REGISTRAR VIAJE");
            System.out.println("10.MOSTRAR VIAJES");
            System.out.println("11.REGISTRAR PAGO");
            System.out.println("12.MOSTRAR PAGOS");
            System.out.println("SELEIONE UNA OPCION");
            opc = sc.nextInt();
            switch (opc) {
                case 1:
                    obj.registrarPersona();
                    break;
                case 2:
                    obj.mostrarClientes();
                    break;
                case 3:
                    obj.mostrarConductores();
                    break;
                case 4:
                    obj.mostrarConductoresDisponibles();
                    break;
                case 5:
                    obj.registrarVehiculo();
                    break;
                case 6:
                    obj.mostrarVehiculos();
                    break;
                case 7:
                    obj.pedirTaxi();
                    break;
                case 8:
                    obj.finalizarViaje();
                    break;
                case 9:
                    obj.registrarViaje();
                    break;
                case 10:
                    obj.mostrarViajes();
                    break;
                case 11:
                    obj.registrarPago();
                    break;
                case 12:
                    obj.mostrarPagos();
                    break;
                default:
                    continuar = false;
                    break;
            }

        } while (continuar);

    }
}

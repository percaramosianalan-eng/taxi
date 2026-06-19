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
public class Cliente extends Persona {

    private String direccion;
    private String metodoPago;

    Scanner sc = new Scanner(System.in);

    public Cliente() {
    }

    public Cliente(String direccion, String metodoPago, int carnet, int telefono, String nombre) {

        super(carnet, telefono, nombre);

        this.direccion = direccion;
        this.metodoPago = metodoPago;
    }

    @Override
    public void registrar() {

        super.registrar();
        sc.nextLine();

        System.out.println("Digite su direccion:");
        setDireccion(sc.nextLine());

        System.out.println("Digite su metodo de pago:");
        setMetodoPago(sc.nextLine());

        System.out.println("=== CLIENTE REGISTRADO ===");
    }

    @Override
    public void mostrar() {

        super.mostrar();

        System.out.println("DIRECCION: " + getDireccion());
        System.out.println("METODO PAGO: " + getMetodoPago());
    }

    public void pedirTaxi() {

        String origen;
        String destino;

        System.out.println("Digite origen:");
        origen = sc.nextLine();

        System.out.println("Digite destino:");
        destino = sc.nextLine();

        System.out.println("Taxi solicitado desde " + origen + " hasta " + destino);
    }

    public void cancelarViaje() {

        System.out.println("Viaje cancelado");
    }

    
    //GETTER SETTER
    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Taxi;

/**
 *
 * @author ALAN
 */
import java.util.Scanner;

public class Pago {

    private double monto;
    private String metodoPago;
    private String fechaPago;

    Scanner sc = new Scanner(System.in);

    public Pago() {
    }

    public Pago(double monto,
            String metodoPago,
            String fechaPago) {

        this.monto = monto;
        this.metodoPago = metodoPago;
        this.fechaPago = fechaPago;
    }

    public void realizarPago() {

        System.out.println("Digite monto:");
        setMonto(sc.nextDouble());
        sc.nextLine();

        System.out.println("Digite metodo de pago:");
        setMetodoPago(sc.nextLine());

        System.out.println("Digite fecha de pago:");
        setFechaPago(sc.nextLine());

        System.out.println("=== PAGO REALIZADO ===");
    }

    public void mostrar() {

        System.out.println("MONTO: " + getMonto());
        System.out.println("METODO PAGO: " + getMetodoPago());
        System.out.println("FECHA PAGO: " + getFechaPago());
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

}

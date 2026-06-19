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

public class TaxiVip extends Vehiculo {
  Scanner sc = new Scanner(System.in);
    private double servicioExtra;

public double obtenerPrecioVisual(double distancia) {
   
    return (distancia * 8) + 10; 
}
  

    public TaxiVip() {
    }

    public TaxiVip(double servicioExtra,String placa,String modelo,int año,String color) {

        super(placa, modelo, año, color);

        this.servicioExtra = servicioExtra;
    }

    @Override
    public void calcularTarifa() {

        double distancia;
        double total;

        System.out.println("Digite distancia:");
        distancia = sc.nextDouble();

        total = (distancia * 8) + 10;

        System.out.println("TOTAL TAXI VIP: " + total);
    }

    public double getServicioExtra() {
        return servicioExtra;
    }

    public void setServicioExtra(double servicioExtra) {
        this.servicioExtra = servicioExtra;
    }

}

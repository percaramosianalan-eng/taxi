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

public class TaxiNormal extends Vehiculo {

    Scanner sc = new Scanner(System.in);

    private double tarifaBase;

    public double obtenerPrecioVisual(double distancia) {

        return distancia * 5;
    }

    public TaxiNormal() {
    }

    public TaxiNormal(double tarifaBase, String placa, String modelo, int año, String color) {
        super(placa, modelo, año, color);

        this.tarifaBase = tarifaBase;
    }

    @Override
    public void calcularTarifa() {

        double distancia;
        double total;

        System.out.println("Digite distancia:");
        distancia = sc.nextDouble();

        total = distancia * 5;

        System.out.println("TOTAL TAXI NORMAL: " + total);
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

}

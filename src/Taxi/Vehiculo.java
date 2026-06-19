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

public class Vehiculo {

    private String placa;
    private String modelo;
    private int año;
    private String color;

    Scanner sc = new Scanner(System.in);

    public Vehiculo() {
    }

    public Vehiculo(String placa,String modelo,int año,String color) {
        this.placa = placa;
        this.modelo = modelo;
        this.año = año;
        this.color = color;
    }

    public void registrar() {

        sc.nextLine();

        System.out.println("Digite placa:");
        setPlaca(sc.nextLine());
        System.out.println("Digite modelo:");
        setModelo(sc.nextLine());
        System.out.println("Digite año:");
        setAño(sc.nextInt());
        sc.nextLine();
        System.out.println("Digite color:");
        setColor(sc.nextLine());
        System.out.println("=== VEHICULO REGISTRADO ===");
    }

    public void mostrar() {
        System.out.println("PLACA: " + getPlaca());
        System.out.println("MODELO: " + getModelo());
        System.out.println("AÑO: " + getAño());
        System.out.println("COLOR: " + getColor());
    }

    public void calcularTarifa() {

        System.out.println("Calculando tarifa...");
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

}

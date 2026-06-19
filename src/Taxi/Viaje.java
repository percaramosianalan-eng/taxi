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

public class Viaje {

    private String origen;
    private String destino;
    private double distancia;
    private String fechaHora;

    Scanner sc = new Scanner(System.in);

    public Viaje() {
    }

    public Viaje(String origen,
            String destino,
            double distancia,
            String fechaHora) {

        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;
        this.fechaHora = fechaHora;
    }

    public void registrarViaje() {

        sc.nextLine();

        System.out.println("Digite origen:");
        setOrigen(sc.nextLine());

        System.out.println("Digite destino:");
        setDestino(sc.nextLine());

        System.out.println("Digite distancia:");
        setDistancia(sc.nextDouble());
        sc.nextLine();

        System.out.println("Digite fecha y hora:");
        setFechaHora(sc.nextLine());

        System.out.println("=== VIAJE REGISTRADO ===");
    }

    public void iniciarViaje() {

        System.out.println("Viaje iniciado");
    }

    public void finalizarViaje() {

        System.out.println("Viaje finalizado");
    }

    public void mostrar() {

        System.out.println("ORIGEN: " + getOrigen());
        System.out.println("DESTINO: " + getDestino());
        System.out.println("DISTANCIA: " + getDistancia());
        System.out.println("FECHA/HORA: " + getFechaHora());
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

}
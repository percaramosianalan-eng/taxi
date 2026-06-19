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
public class Conductor extends Persona {

    private String licencia;
    private int añosExperiencia;
    private String estado;
private Vehiculo vehiculoAsignado; 

public Vehiculo getVehiculoAsignado() { return vehiculoAsignado; }
public void setVehiculoAsignado(Vehiculo vehiculoAsignado) { this.vehiculoAsignado = vehiculoAsignado; }
    Scanner sc = new Scanner(System.in);

    public Conductor() {

        this.estado = "Disponible";
    }

    public Conductor(String licencia, int añosExperiencia, String estado, int carnet, int telefono, String nombre) {
        super(carnet, telefono, nombre);

        this.licencia = licencia;
        this.añosExperiencia = añosExperiencia;
        this.estado = estado;
    }

    @Override
    public void registrar() {

        super.registrar();
        sc.nextLine();

        System.out.println("Digite licencia:");
        setLicencia(sc.nextLine());

        System.out.println("Digite años de experiencia:");
        setAñosExperiencia(sc.nextInt());

        setEstado("Disponible");

        System.out.println("=== CONDUCTOR REGISTRADO ===");
    }

    @Override
    public void mostrar() {

        super.mostrar();

        System.out.println("LICENCIA: " + getLicencia());
        System.out.println("AÑOS EXPERIENCIA: " + getAñosExperiencia());
        System.out.println("ESTADO: " + getEstado());
    }

    public void aceptarViaje() {
        setEstado("Ocupado");
        System.out.println("Conductor acepto el viaje");
        System.out.println("Estado actualizado a OCUPADO");
    }

    public void finalizarViaje() {
        setEstado("Disponible");
        System.out.println("Conductor finalizo el viaje");
        System.out.println("Estado actualizado a DISPONIBLE");
    }

    //GETTER SETTER
    public String getLicencia() {
        return licencia;
    }
    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }
    public int getAñosExperiencia() {
        return añosExperiencia;
    }
    public void setAñosExperiencia(int añosExperiencia) {
        this.añosExperiencia = añosExperiencia;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
}

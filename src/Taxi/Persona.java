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
public class Persona {

    private int carnet;
    private int telefono;
    private String nombre;

    Scanner sc = new Scanner(System.in);

    public Persona() {
    }

    public Persona(int carnet, int telefono, String nombre) {
        this.carnet = carnet;
        this.telefono = telefono;
        this.nombre = nombre;
    }

    public void registrar() {

        System.out.println("Digite su nombre:");
        setNombre(sc.nextLine());

        System.out.println("Digite su telefono:");
        setTelefono(sc.nextInt());

        System.out.println("Digite su carnet:");
        setCarnet(sc.nextInt());
    }

    public void mostrar() {

        System.out.println("NOMBRE: " + getNombre());
        System.out.println("TELEFONO: " + getTelefono());
        System.out.println("CARNET: " + getCarnet());
    }

    public int getCarnet() {
        return carnet;
    }

    public void setCarnet(int carnet) {
        this.carnet = carnet;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}
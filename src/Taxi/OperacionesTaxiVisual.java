/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Taxi;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ALAN
 */
public class OperacionesTaxiVisual {

    List<Cliente> listaCliente = new ArrayList<>();
    List<Conductor> listaConductor = new ArrayList<>();
    List<Vehiculo> listaVehiculo = new ArrayList<>();
    List<Viaje> listaViaje = new ArrayList<>();
    List<Pago> listaPago = new ArrayList<>();

    
    public void registrarCliente(String direccion, String metodoPago,
            int carnet, int telefono, String nombre) {
        Cliente c = new Cliente();
        c.setCarnet(carnet);
        c.setTelefono(telefono);
        c.setNombre(nombre);
        c.setDireccion(direccion);
        c.setMetodoPago(metodoPago);
        listaCliente.add(c);
    }
    public boolean existeCliente(int carnet) {
        for (Cliente c : listaCliente) {
            if (c.getCarnet() == carnet) {
                return true;
            }
        }
        return false;
    }

   
    public boolean existeConductor(int carnet) {
      
        for (Conductor con : listaConductor) {
            
            if (con.getCarnet() == carnet) {
                return true; //
            }
        }
        return false; 
    }

    public void registrarConductor(String licencia, int añosExperiencia, int carnet, int telefono, String nombre) {

        Conductor con = new Conductor();

        con.setLicencia(licencia);
        con.setAñosExperiencia(añosExperiencia);
        con.setCarnet(carnet);
        con.setTelefono(telefono);
        con.setNombre(nombre);

        listaConductor.add(con);
    }

  public Cliente buscarClientePorNombre(String nombre) {
    for (Cliente c : listaCliente) {
        if (c.getNombre().equalsIgnoreCase(nombre)) {
            return c;
        }
    }
    return null; 
}

public Conductor buscarConductorPorNombre(String nombre) {
    for (Conductor con : listaConductor) {
        if (con.getNombre().equalsIgnoreCase(nombre)) {
            return con;
        }
    }
    return null;
}
public boolean vincularVehiculoAConductor(int carnetConductor, Vehiculo nuevoVehiculo) {
    for (Conductor con : listaConductor) {
        if (con.getCarnet() == carnetConductor) {
            con.setVehiculoAsignado(nuevoVehiculo); 
            listaVehiculo.add(nuevoVehiculo);    
            return true;
        }
    }
    return false;
}

    public List<Cliente> getListaCliente() {
        return listaCliente;
    }

    public void setListaCliente(List<Cliente> listaCliente) {
        this.listaCliente = listaCliente;
    }

    public List<Conductor> getListaConductor() {
        return listaConductor;
    }

    public void setListaConductor(List<Conductor> listaConductor) {
        this.listaConductor = listaConductor;
    }

    public List<Vehiculo> getListaVehiculo() {
        return listaVehiculo;
    }

    public void setListaVehiculo(List<Vehiculo> listaVehiculo) {
        this.listaVehiculo = listaVehiculo;
    }

    public List<Viaje> getListaViaje() {
        return listaViaje;
    }

    public void setListaViaje(List<Viaje> listaViaje) {
        this.listaViaje = listaViaje;
    }

    public List<Pago> getListaPago() {
        return listaPago;
    }

    public void setListaPago(List<Pago> listaPago) {
        this.listaPago = listaPago;
    }






}

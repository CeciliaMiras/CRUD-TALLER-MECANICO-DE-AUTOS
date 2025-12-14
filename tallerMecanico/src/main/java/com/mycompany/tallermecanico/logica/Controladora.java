
package com.mycompany.tallermecanico.logica;

import com.mycompany.tallermecanico.persistencia.ControladoraPersistencia;
import com.mycompany.tallermecanico.persistencia.VehiculoJpaController;
import java.util.List;


public class Controladora {
    ControladoraPersistencia  controlPersis=new ControladoraPersistencia();

    public void guardar(String patente, String marca, String modelo, String color, int anio, String nombreDuenio, String telefonoDuenio, String descripcionFalla, double costoEstimado, String estado) {
      //Creamos Vehiculo y asignamos sus valores
      Vehiculo vehiculo=new Vehiculo();
      vehiculo.setPatente(patente);
      vehiculo.setMarca(marca);
      vehiculo.setModelo(modelo);
      vehiculo.setColor(color);
      vehiculo.setAnio(anio);
      vehiculo.setNombreDuenio(nombreDuenio);
      vehiculo.setTelefonoDuenio(telefonoDuenio);
      
      //Creamos la orden y asignamos sus valores
      OrdenServicio ordenServicio=new OrdenServicio();
      ordenServicio.setDescripcionFalla(descripcionFalla);
      ordenServicio.setCostoEstimado(costoEstimado);
      ordenServicio.setEstado(estado);
      ordenServicio.setVehiculo(vehiculo);
      controlPersis.guardar(vehiculo,ordenServicio);
    }

   

    public List<OrdenServicio> traerOrden() {
        return controlPersis.traerOrden();
    }

    public void borrarOrden(int num_cliente) {
        controlPersis.borrarOrden(num_cliente);
    }

    public OrdenServicio traerOrden(int num_cliente) {
     return controlPersis.traerOrden(num_cliente);
    }

 
    public void modificarOrden(OrdenServicio ordenServicio, String patente, String marca, String modelo, String color, int anio, String nombreDuenio, String telefonoDuenio, String descripcionFalla, double costoEstimado, String estado) {
        ordenServicio.setCostoEstimado(costoEstimado);
        ordenServicio.setDescripcionFalla(descripcionFalla);
        ordenServicio.setEstado(estado);
        controlPersis.modificarOrden(ordenServicio);
        Vehiculo vehiculo=this.buscarVehiculo(ordenServicio.getVehiculo().getIdVehiculo());
        vehiculo.setAnio(anio);
        vehiculo.setColor(color);
        vehiculo.setMarca(marca);
        vehiculo.setModelo(modelo);
        vehiculo.setNombreDuenio(nombreDuenio);
        vehiculo.setPatente(patente);
        vehiculo.setTelefonoDuenio(telefonoDuenio);
        this.modificarVehiculo(vehiculo);
    }

    private Vehiculo buscarVehiculo(int idVehiculo) {
        return controlPersis.traerVehiculo(idVehiculo);
    }

    private void modificarVehiculo(Vehiculo vehiculo) {
        controlPersis.modificarVehiculo(vehiculo);
    }

    

   
}

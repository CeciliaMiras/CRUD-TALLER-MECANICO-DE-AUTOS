
package com.mycompany.tallermecanico.persistencia;

import com.mycompany.tallermecanico.logica.OrdenServicio;
import com.mycompany.tallermecanico.logica.Vehiculo;
import com.mycompany.tallermecanico.persistencia.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ControladoraPersistencia {
    OrdenServicioJpaController ordenJpa=new OrdenServicioJpaController();
    VehiculoJpaController vehiculoJpa=new VehiculoJpaController();

    public void guardar(Vehiculo vehiculo, OrdenServicio ordenServicio) {
        //Crear en la BD vehiculo
        vehiculoJpa.create(vehiculo);
        //Crear en la Bd OrdenServicio
        ordenJpa.create(ordenServicio);
    }

    public List<OrdenServicio> traerOrden() {
      return ordenJpa.findOrdenServicioEntities();
    }

    public void borrarOrden(int num_cliente) {
        try {
            ordenJpa.destroy(num_cliente);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public OrdenServicio traerOrden(int num_cliente) {
        return ordenJpa.findOrdenServicio(num_cliente);
    }

    public void modificarOrden(OrdenServicio ordenServicio) {
        try {
            ordenJpa.edit(ordenServicio);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Vehiculo traerVehiculo(int idVehiculo) {
        return vehiculoJpa.findVehiculo(idVehiculo);
    }

    public void modificarVehiculo(Vehiculo vehiculo) {
        try {
            vehiculoJpa.edit(vehiculo);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

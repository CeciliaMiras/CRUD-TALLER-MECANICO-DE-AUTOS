
package com.mycompany.tallermecanico.logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class OrdenServicio implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int idOrden;
    private String descripcionFalla;
    private Double costoEstimado;
    private String estado;
    @OneToOne
    private Vehiculo vehiculo;

    public OrdenServicio() {
    }

    public OrdenServicio(int idOrden, String descripcionFalla, Double costoEstimado, String estado, Vehiculo vehiculo) {
        this.idOrden = idOrden;
        this.descripcionFalla = descripcionFalla;
        this.costoEstimado = costoEstimado;
        this.estado = estado;
        this.vehiculo = vehiculo;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public String getDescripcionFalla() {
        return descripcionFalla;
    }

    public void setDescripcionFalla(String descripcionFalla) {
        this.descripcionFalla = descripcionFalla;
    }

    public Double getCostoEstimado() {
        return costoEstimado;
    }

    public void setCostoEstimado(Double costoEstimado) {
        this.costoEstimado = costoEstimado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public String toString() {
        return "OrdenServicio{" + "idOrden=" + idOrden + ", descripcionFalla=" + descripcionFalla + ", costoEstimado=" + costoEstimado + ", estado=" + estado + ", vehiculo=" + vehiculo + '}';
    }
    
}

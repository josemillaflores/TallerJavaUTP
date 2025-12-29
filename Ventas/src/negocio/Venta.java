/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negocio;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author jlmil
 */
public class Venta {
    private int IdVenta;
    private String cliente;
    private Date fecha;
    private ArrayList<DetalleVenta> detalles;

    public Venta() {
        this.detalles = new ArrayList<>();
        this.fecha = new Date();
        
        
    }

    public Venta( String cliente) {
         
        this.cliente = cliente;
      
    }
    
    public void agregarDetalle(DetalleVenta detalle){
        
        detalles.add(detalle);
        
        
    }
    
    public double getTotal(){
    double total =0;
    for (DetalleVenta detalle : detalles){
        total += detalle.getSubtotal();
     }
        return total;
    }

    public String getCliente() {
        return cliente;
    }

    public ArrayList<DetalleVenta> getDetalles() {
        return detalles;
    }

    public Date getFecha() {
        return fecha;
    }

    public int getIdVenta() {
        return IdVenta;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    
    
   
    public void setDetalles(ArrayList<DetalleVenta> detalles) {
        this.detalles = detalles;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public void setIdVenta(int idVenta) {
        this.IdVenta = idVenta;
    }
    
}
 

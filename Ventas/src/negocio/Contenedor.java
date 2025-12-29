/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negocio;

import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author jlmil
 */
public class Contenedor {
    private static ArrayList<Venta> ventas = new ArrayList<>();

    public static void agregarVenta(Venta venta) {
        ventas.add(venta);
    }

    public static void eliminarVenta(int idVenta) {
        Iterator<Venta> iterator = ventas.iterator();
        while (iterator.hasNext()) {
            Venta venta = iterator.next();
            if (venta.getIdVenta() == idVenta) {
                iterator.remove();
                break;
            }
        }
    }

    public static Venta buscarVenta(int idVenta) {
        for (Venta venta : ventas) {
            if (venta.getIdVenta() == idVenta) {
                return venta;
            }
        }
        return null;
    }

    public static ArrayList<Venta> getTodasVentas() {
        return ventas;
    }

    public static String mostrarVentas() {
        StringBuilder sb = new StringBuilder();
        for (Venta venta : ventas) {
            sb.append("Venta ID: ").append(venta.getIdVenta())
              .append(" - Cliente: ").append(venta.getCliente())
              .append(" - Total: $").append(venta.getTotal())
              .append("\n");
        }
        return sb.toString();
    }
}
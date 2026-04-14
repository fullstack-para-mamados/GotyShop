package com.example.GotyStore.repository;

import com.example.GotyStore.Model.Venta;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class VentaRepository {

    private List<Venta> listaVentas = new ArrayList<>();

    public List<Venta> obtenerVentas() {
        return listaVentas;
    }

    public Venta buscarPorId(int id) {
        for (Venta venta : listaVentas) {
            if (venta.getId() == id) {
                return venta;
            }
        }
        return null;
    }

    public Venta guardar(Venta venta) {
        listaVentas.add(venta);
        return venta;
    }

    public Venta actualizar(Venta venta) {
        int idPosicion = -1;

        for (int i = 0; i < listaVentas.size(); i++) {
            if (listaVentas.get(i).getId() == venta.getId()) {
                idPosicion = i;
                break;
            }
        }

        if (idPosicion >= 0) {
            Venta ventaActualizada = new Venta();
            ventaActualizada.setId(venta.getId());
            ventaActualizada.setFecha(venta.getFecha());
            ventaActualizada.setNombreCliente(venta.getNombreCliente());
            ventaActualizada.setTituloJuego(venta.getTituloJuego());
            ventaActualizada.setCantidad(venta.getCantidad());
            ventaActualizada.setTotal(venta.getTotal());

            listaVentas.set(idPosicion, ventaActualizada);
            return ventaActualizada;
        }

        return null;
    }

    public void eliminar(int id) {
        listaVentas.removeIf(x -> x.getId() == id);
    }
}

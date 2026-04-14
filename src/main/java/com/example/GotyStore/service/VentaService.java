package com.example.GotyStore.service;

import com.example.GotyStore.Model.Venta;
import com.example.GotyStore.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    public List<Venta> get_ventas() {
        return ventaRepository.obtenerVentas();
    }

    public Venta save_venta(Venta venta) {
        return ventaRepository.guardar(venta);
    }

    public Venta getVentaId(int id) {
        return ventaRepository.buscarPorId(id);
    }

    public Venta update_venta(Venta venta) {
        return ventaRepository.actualizar(venta);
    }

    public String deleteVenta(int id) {
        ventaRepository.eliminar(id);
        return "Venta eliminada";
    }
}

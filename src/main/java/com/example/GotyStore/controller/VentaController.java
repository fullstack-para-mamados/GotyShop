package com.example.GotyStore.controller;

import com.example.GotyStore.Model.Venta;
import com.example.GotyStore.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ventas")
@CrossOrigin("*")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @GetMapping
    public List<Venta> listarVentas() {
        return ventaService.get_ventas();
    }

    @PostMapping
    public Venta agregarVenta(@RequestBody Venta venta) {
        return ventaService.save_venta(venta);
    }

    @GetMapping("/{id}")
    public Venta buscarVenta(@PathVariable int id) {
        return ventaService.getVentaId(id);
    }

    @PutMapping("/{id}")
    public Venta actualizarVenta(@PathVariable int id, @RequestBody Venta venta) {
        venta.setId(id);
        return ventaService.update_venta(venta);
    }

    @DeleteMapping("/{id}")
    public String eliminarVenta(@PathVariable int id) {
        return ventaService.deleteVenta(id);
    }
}

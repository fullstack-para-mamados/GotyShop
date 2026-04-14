package com.example.GotyStore.controller;

import com.example.GotyStore.Model.Juego;
import com.example.GotyStore.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/juegos")
@CrossOrigin("*")
public class JuegoController {

    @Autowired
    private JuegoService juegoService;

    @GetMapping
    public List<Juego> listarJuegos() {
        return juegoService.get_juegos();
    }

    @PostMapping
    public Juego agregarJuego(@RequestBody Juego juego) {
        return juegoService.save_juego(juego);
    }

    @GetMapping("/{id}")
    public Juego buscarJuego(@PathVariable int id) {
        return juegoService.getJuegoId(id);
    }

    @PutMapping("/{id}")
    public Juego actualizarJuego(@PathVariable int id, @RequestBody Juego juego) {
        // el id lo usaremos mas adelante
        return juegoService.update_juego(juego);
    }

    @DeleteMapping("/{id}")
    public String eliminarJuego(@PathVariable int id) {
        return juegoService.deleteJuego(id);
    }
}
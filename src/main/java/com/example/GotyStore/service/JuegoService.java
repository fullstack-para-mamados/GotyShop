package com.example.GotyStore.service; // Asegúrate de que coincida con tu estructura de paquetes

import com.example.GotyStore.Model.Juego;
import com.example.GotyStore.repository.JuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JuegoService {

    @Autowired
    private JuegoRepository juegoRepository;

    // Obtener todos los juegos
    public List<Juego> get_juegos() {
        return juegoRepository.obtenerJuegos();
    }

    // Guardar un nuevo juego
    public Juego save_juego(Juego juego) {
        return juegoRepository.guardar(juego);
    }

    // Buscar un juego por su ID
    public Juego getJuegoId(int id) {
        return juegoRepository.buscarPorId(id);
    }

    // Actualizar un juego
    public Juego update_juego(Juego juego) {
        return juegoRepository.actualizar(juego);
    }

    // Eliminar un juego
    public String deleteJuego(int id) {
        juegoRepository.eliminar(id);
        return "Juego eliminado";
    }
}
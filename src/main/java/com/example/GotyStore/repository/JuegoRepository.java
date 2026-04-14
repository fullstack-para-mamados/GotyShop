package com.example.GotyStore.repository;

import com.example.GotyStore.Model.Juego; 
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class JuegoRepository {

    
    private List<Juego> listaJuegos = new ArrayList<>();

    
    public List<Juego> obtenerJuegos() {
        return listaJuegos;
    }
    

    


    
    public Juego buscarPorId(int id) {
        for (Juego juego : listaJuegos) {
            if (juego.getId() == id) {
                return juego;
            }
        }
        return null;
    }

    
    public Juego buscarPorTitulo(String titulo) {
        for (Juego juego : listaJuegos) {
        
            if (juego.getTitulo().equalsIgnoreCase(titulo)) { 
                return juego;
            }
        }
        return null;
    }
    
    public Juego guardar(Juego juego) {
        listaJuegos.add(juego);
        return juego;
    }

    
    public Juego actualizar(Juego juego) {
        int id = 0;
        int idPosicion = 0;

        
        for (int i = 0; i < listaJuegos.size(); i++) {
            if (listaJuegos.get(i).getId() == juego.getId()) {
                id = juego.getId();
                idPosicion = i;
            }
        }

        
        Juego juegoActualizado = new Juego();
        juegoActualizado.setId(id);
        juegoActualizado.setTitulo(juego.getTitulo());
        juegoActualizado.setDesarrollador(juego.getDesarrollador());
        juegoActualizado.setPlataforma(juego.getPlataforma());
        juegoActualizado.setAnioLanzamiento(juego.getAnioLanzamiento());
        juegoActualizado.setGenero(juego.getGenero());

        
        listaJuegos.set(idPosicion, juegoActualizado);
        
        return juegoActualizado;
    }

    public void eliminar(int id) {
        
        
        Juego juego = buscarPorId(id);
        if (juego != null) {
            listaJuegos.remove(juego);
        }

        
        int idPosicion = -1;
        for (int i = 0; i < listaJuegos.size(); i++) {
            if (listaJuegos.get(i).getId() == id) {
                idPosicion = i;
                break;
            }
        }
        if (idPosicion >= 0) {
            listaJuegos.remove(idPosicion);
        }
 

        
        listaJuegos.removeIf(x -> x.getId() == id);
       
    }
    
}
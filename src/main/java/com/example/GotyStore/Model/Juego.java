package com.example.GotyStore.Model; 

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Juego {

    private int id;
    private String titulo;
    private String desarrollador;
    private String plataforma;
    private String anioLanzamiento;
    private String genero;
    
}
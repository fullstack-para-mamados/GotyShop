package com.example.GotyStore.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Venta {

    private int id;
    private String fecha;
    private String nombreCliente;
    private String tituloJuego;
    private int cantidad;
    private double total;
}

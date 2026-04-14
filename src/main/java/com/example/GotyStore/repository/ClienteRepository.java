package com.example.GotyStore.repository;

import com.example.GotyStore.Model.Cliente;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ClienteRepository {

    private List<Cliente> listaClientes = new ArrayList<>();

    public List<Cliente> obtenerClientes() {
        return listaClientes;
    }

    public Cliente buscarPorId(int id) {
        for (Cliente cliente : listaClientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public Cliente guardar(Cliente cliente) {
        listaClientes.add(cliente);
        return cliente;
    }

    public Cliente actualizar(Cliente cliente) {
        int idPosicion = -1;

        for (int i = 0; i < listaClientes.size(); i++) {
            if (listaClientes.get(i).getId() == cliente.getId()) {
                idPosicion = i;
                break;
            }
        }

        if (idPosicion >= 0) {
            Cliente clienteActualizado = new Cliente();
            clienteActualizado.setId(cliente.getId());
            clienteActualizado.setNombre(cliente.getNombre());
            clienteActualizado.setCorreo(cliente.getCorreo());
            clienteActualizado.setDireccion(cliente.getDireccion());
            clienteActualizado.setTelefono(cliente.getTelefono());

            listaClientes.set(idPosicion, clienteActualizado);
            return clienteActualizado;
        }

        return null;
    }

    public void eliminar(int id) {
        listaClientes.removeIf(x -> x.getId() == id);
    }
}

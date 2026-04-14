package com.example.GotyStore.service;

import com.example.GotyStore.Model.Cliente;
import com.example.GotyStore.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> get_clientes() {
        return clienteRepository.obtenerClientes();
    }

    public Cliente save_cliente(Cliente cliente) {
        return clienteRepository.guardar(cliente);
    }

    public Cliente getClienteId(int id) {
        return clienteRepository.buscarPorId(id);
    }

    public Cliente update_cliente(Cliente cliente) {
        return clienteRepository.actualizar(cliente);
    }

    public String deleteCliente(int id) {
        clienteRepository.eliminar(id);
        return "Cliente eliminado";
    }
}

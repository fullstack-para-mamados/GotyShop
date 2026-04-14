package com.example.GotyStore.controller;

import com.example.GotyStore.Model.Cliente;
import com.example.GotyStore.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
@CrossOrigin("*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteService.get_clientes();
    }

    @PostMapping
    public Cliente agregarCliente(@RequestBody Cliente cliente) {
        return clienteService.save_cliente(cliente);
    }

    @GetMapping("/{id}")
    public Cliente buscarCliente(@PathVariable int id) {
        return clienteService.getClienteId(id);
    }

    @PutMapping("/{id}")
    public Cliente actualizarCliente(@PathVariable int id, @RequestBody Cliente cliente) {
        cliente.setId(id);
        return clienteService.update_cliente(cliente);
    }

    @DeleteMapping("/{id}")
    public String eliminarCliente(@PathVariable int id) {
        return clienteService.deleteCliente(id);
    }
}


package com.example.pedidos.controller;

import org.springframework.web.bind.annotation.*;
import com.example.pedidos.model.Pedido;
import com.example.pedidos.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public String criar(@RequestBody Pedido pedido) {
        return service.processar(pedido);
    }
}


package com.example.pedidos.chain;

import com.example.pedidos.model.Pedido;

public class ValidadorEstoque extends Validador {
    public void validar(Pedido pedido) {
        if (pedido.quantidade <= 0) {
            throw new RuntimeException("Estoque insuficiente");
        }
        if (proximo != null) proximo.validar(pedido);
    }
}

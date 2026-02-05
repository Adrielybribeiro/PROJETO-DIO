
package com.example.pedidos.chain;

import com.example.pedidos.model.Pedido;

public class ValidadorPagamento extends Validador {
    public void validar(Pedido pedido) {
        if (pedido.tipoPagamento == null || pedido.tipoPagamento.isEmpty()) {
            throw new RuntimeException("Pagamento invalido");
        }
        if (proximo != null) proximo.validar(pedido);
    }
}


package com.example.pedidos.factory;

import com.example.pedidos.strategy.*;

public class PagamentoFactory {

    public static PagamentoStrategy criar(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "cartao" -> new CartaoPagamento();
            case "pix" -> new PixPagamento();
            case "boleto" -> new BoletoPagamento();
            default -> throw new IllegalArgumentException("Tipo invalido");
        };
    }
}


package com.example.pedidos.strategy;

public class CartaoPagamento implements PagamentoStrategy {
    public String pagar(double valor) {
        return "Pagamento no CARTAO aprovado: R$ " + valor;
    }
}

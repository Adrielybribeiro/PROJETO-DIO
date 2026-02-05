
package com.example.pedidos.strategy;

public class PixPagamento implements PagamentoStrategy {
    public String pagar(double valor) {
        return "Pagamento via PIX realizado: R$ " + valor;
    }
}

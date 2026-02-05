
package com.example.pedidos.strategy;

public class BoletoPagamento implements PagamentoStrategy {
    public String pagar(double valor) {
        return "Boleto gerado: R$ " + valor;
    }
}

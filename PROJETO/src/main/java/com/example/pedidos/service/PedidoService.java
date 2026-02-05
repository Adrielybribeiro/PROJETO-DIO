
package com.example.pedidos.service;

import org.springframework.stereotype.Service;
import com.example.pedidos.model.Pedido;
import com.example.pedidos.factory.PagamentoFactory;
import com.example.pedidos.chain.*;

@Service
public class PedidoService {

    public String processar(Pedido pedido) {

        Validador v1 = new ValidadorEstoque();
        Validador v2 = new ValidadorPagamento();
        v1.setProximo(v2);

        v1.validar(pedido);

        return PagamentoFactory.criar(pedido.tipoPagamento).pagar(100.0);
    }
}

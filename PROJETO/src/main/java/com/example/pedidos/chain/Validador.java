
package com.example.pedidos.chain;

import com.example.pedidos.model.Pedido;

public abstract class Validador {
    protected Validador proximo;

    public Validador setProximo(Validador proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract void validar(Pedido pedido);
}

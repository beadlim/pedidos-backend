package com.anbima.pedidos.listener;

import com.anbima.pedidos.model.Pedido;
import com.anbima.pedidos.service.PedidoService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PedidoListener {

    private final PedidoService service;

    public PedidoListener(PedidoService service) {
        this.service = service;
    }

    @Scheduled(fixedRate = 5000)
    public void processarPedidos() {
        List<Pedido> pedidos = service.listarPedidos();

        for (Pedido pedido : pedidos) {
            if ("RECEBIDO".equalsIgnoreCase(pedido.getStatus())) {
                service.atualizarStatus(pedido.getId(), "ENTREGUE");
                System.out.println("Pedido " + pedido.getId() + " atualizado para ENTREGUE.");
            }
        }
    }
}


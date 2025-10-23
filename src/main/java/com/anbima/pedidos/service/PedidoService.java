package com.anbima.pedidos.service;

import com.anbima.pedidos.model.Pedido;
import com.anbima.pedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarPedidos() {
        return repository.findAll();
    }

    @Transactional
    public Pedido processarStringPosicional(String linha) {
        System.out.println(">>>> Linha recebida: '" + linha + "' (" + linha.length() + " caracteres)");
        if (linha.length() != 40) {
            throw new IllegalArgumentException("Linha deve ter exatamente 40 caracteres");
        }

        String tipoLanche = linha.substring(0, 10).trim();
        String proteina = linha.substring(10, 20).trim();
        String acompanhamento = linha.substring(20, 30).trim();
        int quantidade = Integer.parseInt(linha.substring(30, 32).trim());
        String bebida = linha.substring(32, 40).trim();

        BigDecimal precoBase;
        switch (tipoLanche.toUpperCase()) {
            case "HAMBURGUER": precoBase = BigDecimal.valueOf(20); break;
            case "PASTEL": precoBase = BigDecimal.valueOf(15); break;
            default: precoBase = BigDecimal.valueOf(12); break;
        }

        BigDecimal desconto = BigDecimal.ZERO;
        if (tipoLanche.equalsIgnoreCase("HAMBURGUER") &&
                proteina.equalsIgnoreCase("CARNE") &&
                acompanhamento.equalsIgnoreCase("SALADA")) {
            desconto = precoBase.multiply(BigDecimal.valueOf(0.1));
        }

        BigDecimal valorTotal = precoBase.multiply(BigDecimal.valueOf(quantidade)).subtract(desconto);

        Pedido pedido = new Pedido();
        pedido.setTipoLanche(tipoLanche);
        pedido.setProteina(proteina);
        pedido.setAcompanhamento(acompanhamento);
        pedido.setQuantidade(quantidade);
        pedido.setBebida(bebida);
        pedido.setValor(valorTotal);
        pedido.setStatus("RECEBIDO");

        return repository.save(pedido);
    }

    @Transactional(readOnly = true)
    public Optional<Pedido> buscarPedido(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Pedido atualizarStatus(Long id, String status) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado"));
        pedido.setStatus(status);
        return repository.save(pedido);
    }
}


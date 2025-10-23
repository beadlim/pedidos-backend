package com.anbima.pedidos.model;

import jakarta.persistence.*;
        import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipoLanche;
    private String proteina;
    private String acompanhamento;
    private int quantidade;
    private String bebida;
    private BigDecimal valor;
    private String status;
    private LocalDateTime criadoEm;

    public Pedido() {
        this.criadoEm = LocalDateTime.now();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTipoLanche() { return tipoLanche; }
    public void setTipoLanche(String tipoLanche) { this.tipoLanche = tipoLanche; }
    public String getProteina() { return proteina; }
    public void setProteina(String proteina) { this.proteina = proteina; }
    public String getAcompanhamento() { return acompanhamento; }
    public void setAcompanhamento(String acompanhamento) { this.acompanhamento = acompanhamento; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public String getBebida() { return bebida; }
    public void setBebida(String bebida) { this.bebida = bebida; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }
}

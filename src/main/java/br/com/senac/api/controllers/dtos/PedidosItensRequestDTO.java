package br.com.senac.api.controllers.dtos;

import br.com.senac.api.modelos.Pedidos;

public class PedidosItensRequestDTO {
    private Integer qtd;
    private double valorUnitario;
    private Long pedidoId;

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }
}

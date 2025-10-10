package br.com.senac.api.services;

import br.com.senac.api.controllers.dtos.PedidosRequestDTO;
import br.com.senac.api.modelos.Pedidos;
import br.com.senac.api.repositorios.PedidosRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PedidosService {

    @Autowired
    private PedidosRepositorio pedidosRepositorio;

    public List<Pedidos> listar(){
        return pedidosRepositorio.findAll();
    }

    public Pedidos criar(PedidosRequestDTO pedido){
        return pedidosRepositorio.save(this.pedidoRequestDtoParaPredido(pedido));
    }
    public Pedidos atualizar(Long id,PedidosRequestDTO pedido){
        if(pedidosRepositorio.existsById(id)==false){
          throw new RuntimeException("Pedido não encontrado");
        }
        Pedidos pedidosPersist = pedidoRequestDtoParaPredido(pedido);
        pedidosPersist.setId(id);

        return pedidosRepositorio.save(pedidosPersist);
    }

    public void excluir(Long id){
        if(!pedidosRepositorio.existsById(id)){
            throw new RuntimeException("Pedido não encontrado");
        }

        pedidosRepositorio.deleteById(id);
    }

    public Pedidos listarById(Long id ){
        Optional<Pedidos> pedidosResult = pedidosRepositorio.findById(id);
        if(pedidosResult.isEmpty()){
            throw new RuntimeException("Pedido não encontrado");
        }
        return pedidosResult.get();
    }


    private Pedidos pedidoRequestDtoParaPredido (PedidosRequestDTO entrada){
        Pedidos saida = new Pedidos();

        saida.setDataCriacao(LocalDateTime.now());
        saida.setDataEntrega(entrada.getDataEntrega());
        saida.setDocumentoCliente(entrada.getDocumentoCliente());
        saida.setNomeCliente(entrada.getNomeCliente());

        return saida;
    }
}



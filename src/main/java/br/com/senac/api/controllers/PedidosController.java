package br.com.senac.api.controllers;


import br.com.senac.api.controllers.dtos.PedidosRequestDTO;
import br.com.senac.api.modelos.Pedidos;
import br.com.senac.api.repositorios.PedidosRepositorio;
import br.com.senac.api.services.PedidosService;
import br.com.senac.api.utils.ResponseUtil;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.ResourceBundle;

@Controller
@RequestMapping("/pedidos")
public class PedidosController {

    @Autowired
    private PedidosService pedidosService;

    @GetMapping("/listar")
    public ResponseEntity<List<Pedidos>> listar(){
        return ResponseEntity.ok(pedidosService.listar());
    }

    @PostMapping("/criar")
    public ResponseEntity<Pedidos>criar(@RequestBody PedidosRequestDTO pedido){
        try {
            return ResponseEntity.ok(pedidosService.criar(pedido));
        }catch (Exception e){
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Pedidos>atualizar(@PathVariable Long id, @RequestBody PedidosRequestDTO pedido ){
        try{
            return ResponseEntity.ok(pedidosService.atualizar(id,pedido));
        }catch (Exception e){
            return ResponseEntity.badRequest().body(null);
        }
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<?>deletar (@PathVariable Long id){
        try{
            pedidosService.excluir(id);
            return ResponseEntity.ok(null);
        }catch (Exception e){
            return ResponseEntity.badRequest().body(ResponseUtil.response(e.getMessage()));
        }
    }

    @GetMapping("/listarById/{id}")
    public ResponseEntity<Pedidos> listarById(@PathVariable Long id){
        try {
            return ResponseEntity.ok(pedidosService.listarById(id));
        }catch (Exception e){
            return ResponseEntity.badRequest().body(null);
        }
    }

}

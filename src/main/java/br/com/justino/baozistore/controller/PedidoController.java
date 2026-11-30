package br.com.justino.baozistore.controller;
import br.com.justino.baozistore.model.Pedido;
import br.com.justino.baozistore.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/pedidos")
public class PedidoController {
 private final PedidoService service;
 public PedidoController(PedidoService s){service=s;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Pedido criar(@Valid @RequestBody Pedido p){p.setId(null);return service.criar(p);}
 @GetMapping public List<Pedido> listar(){return service.listar();}
 @GetMapping("/{id}") public Pedido buscar(@PathVariable Long id){return service.buscar(id);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){service.excluir(id);}
}
package br.com.justino.baozistore.service;
import br.com.justino.baozistore.exception.RecursoNaoEncontradoException;
import br.com.justino.baozistore.model.Pedido;
import br.com.justino.baozistore.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class PedidoService {
 private final PedidoRepository pedidos; private final ClienteRepository clientes; private final ProdutoRepository produtos;
 public PedidoService(PedidoRepository p,ClienteRepository c,ProdutoRepository pr){pedidos=p;clientes=c;produtos=pr;}
 public Pedido criar(Pedido p){
  if(!clientes.existsById(p.getClienteId())) throw new RecursoNaoEncontradoException("Cliente não encontrado: "+p.getClienteId());
  if(!produtos.existsById(p.getProdutoId())) throw new RecursoNaoEncontradoException("Produto não encontrado: "+p.getProdutoId());
  return pedidos.save(p);
 }
 public List<Pedido> listar(){return pedidos.findAll();}
 public Pedido buscar(Long id){return pedidos.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Pedido não encontrado: "+id));}
 public void excluir(Long id){if(!pedidos.existsById(id))throw new RecursoNaoEncontradoException("Pedido não encontrado: "+id);pedidos.deleteById(id);}
}
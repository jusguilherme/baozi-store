package br.com.justino.baozistore.controller;
import br.com.justino.baozistore.exception.RecursoNaoEncontradoException;
import br.com.justino.baozistore.model.Cliente;
import br.com.justino.baozistore.repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/clientes")
public class ClienteController {
 private final ClienteRepository repository;
 public ClienteController(ClienteRepository r){repository=r;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public Cliente criar(@Valid @RequestBody Cliente item){item.setId(null);return repository.save(item);}
 @GetMapping public List<Cliente> listar(){return repository.findAll();}
 @GetMapping("/{id}") public Cliente buscar(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Cliente não encontrado: "+id));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void excluir(@PathVariable Long id){if(!repository.existsById(id))throw new RecursoNaoEncontradoException("Cliente não encontrado: "+id);repository.deleteById(id);}
}
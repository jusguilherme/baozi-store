package br.com.justino.baozistore.repository;
import br.com.justino.baozistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<Produto,Long> {}
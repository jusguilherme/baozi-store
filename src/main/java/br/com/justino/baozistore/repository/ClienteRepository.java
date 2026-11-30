package br.com.justino.baozistore.repository;
import br.com.justino.baozistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente,Long> {}
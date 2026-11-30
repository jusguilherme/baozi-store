package br.com.justino.baozistore.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="pedidos")
public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotNull(message="O ID do cliente é obrigatório.") @Column(nullable=false) private Long clienteId;
 @NotNull(message="O ID do produto é obrigatório.") @Column(nullable=false) private Long produtoId;
 @NotNull(message="A quantidade é obrigatória.") @Min(value=1,message="A quantidade deve ser pelo menos 1.") @Column(nullable=false) private Integer quantidade;
 public Pedido() {}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getClienteId(){return clienteId;} public void setClienteId(Long id){clienteId=id;}
 public Long getProdutoId(){return produtoId;} public void setProdutoId(Long id){produtoId=id;}
 public Integer getQuantidade(){return quantidade;} public void setQuantidade(Integer q){quantidade=q;}
}
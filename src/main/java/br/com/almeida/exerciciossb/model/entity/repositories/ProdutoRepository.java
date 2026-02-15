package br.com.almeida.exerciciossb.model.entity.repositories;

import br.com.almeida.exerciciossb.model.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {


}

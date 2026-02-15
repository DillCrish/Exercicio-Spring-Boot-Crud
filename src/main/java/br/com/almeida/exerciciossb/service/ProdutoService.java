package br.com.almeida.exerciciossb.service;

import br.com.almeida.exerciciossb.model.entity.Produto;
import br.com.almeida.exerciciossb.model.entity.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    @Autowired
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto createNewProduto(Produto produto) {
        return produtoRepository.saveAndFlush(produto);
    }

    public List<Produto> getProdutosPage() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> getProdutosById(int idProduto) {
        return produtoRepository.findById(idProduto);
    }

    public void deleteProduto(int idProduto) {
        produtoRepository.deleteById(idProduto);
    }

}

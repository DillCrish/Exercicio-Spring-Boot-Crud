package br.com.almeida.exerciciossb.controller;

import br.com.almeida.exerciciossb.model.entity.Produto;
import br.com.almeida.exerciciossb.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produto")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping("/newProduto")
    public ResponseEntity<Produto> novoProdutoComPrecoEDesconto(Produto produto) {
        var entity = produtoService.createNewProduto(produto);
        return ResponseEntity.ok().body(entity);
    }

    @PutMapping("edit")
    public ResponseEntity<Produto> alterarProduto(Produto produto) {
        var entity = produtoService.createNewProduto(produto);
        return ResponseEntity.ok().body(entity);
    }

    // TODO aplicar consulta paginada
//    @GetMapping("/list")
//    public ResponseEntity<List<Produto>> obterProdutos() {
//        return ResponseEntity.ok().body(produtoService.getProdutos());
//    }

    @GetMapping("/list/{id}")
    public ResponseEntity<Optional<Produto>> obterProdutos(@PathVariable int id) {
        return ResponseEntity.ok().body(produtoService.getProdutosById(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteProduto(@PathVariable int id) {
        produtoService.deleteProduto(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/list/page/{page}")
    public ResponseEntity<List<Produto>> obterProdutosPaginados(@PathVariable int page) {
        return ResponseEntity.ok().body(produtoService.getProdutosPage());
    }

}

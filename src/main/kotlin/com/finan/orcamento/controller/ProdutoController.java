package com.finan.orcamento.controller;

import com.finan.orcamento.model.ProdutoModel;
import com.finan.orcamento.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public ResponseEntity<List<ProdutoModel>> listarTodos() {
        return ResponseEntity.ok(produtoService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoModel> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ProdutoModel> salvar(@RequestBody ProdutoModel produto) {
        return ResponseEntity.ok(produtoService.salvarProduto(produto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoModel> atualizar(@PathVariable Long id, @RequestBody ProdutoModel produto) {
        return ResponseEntity.ok(produtoService.atualizarProduto(id, produto));
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        produtoService.deletarProduto(id);
    }

    // Endpoint para pesquisa por nome (para o modal)
    @GetMapping("/search")
    public ResponseEntity<List<ProdutoModel>> search(@RequestParam String searchTerm) {
        return ResponseEntity.ok(produtoService.pesquisarPorNome(searchTerm));
    }
}
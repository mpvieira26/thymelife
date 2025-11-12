package com.finan.orcamento.service;

import com.finan.orcamento.model.ProdutoModel;
import com.finan.orcamento.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    // Buscar todos os produtos
    public List<ProdutoModel> buscarTodos() {
        return produtoRepository.findAll();
    }

    // Buscar produto por ID
    public ProdutoModel buscarPorId(Long id) {
        return produtoRepository.findById(id).orElse(null);
    }

    // Salvar produto
    public ProdutoModel salvarProduto(ProdutoModel produto) {
        return produtoRepository.save(produto);
    }

    // Atualizar produto
    public ProdutoModel atualizarProduto(Long id, ProdutoModel produto) {
        produto.setId(id);
        return produtoRepository.save(produto);
    }

    // Deletar produto
    public void deletarProduto(Long id) {
        produtoRepository.deleteById(id);
    }

    // Pesquisar produto por nome
    public List<ProdutoModel> pesquisarPorNome(String nome) {
        return produtoRepository.findByNomeProdutoContainingIgnoreCase(nome);
    }
}

package com.washiner.produto.service;

import com.washiner.produto.model.ProdutoModel;
import com.washiner.produto.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    public ProdutoModel salvarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }

    public List<ProdutoModel> listarProdutosService(){
        return produtoRepository.findAll();
    }

    public ProdutoModel buscarPorId(Long id){
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }

    public ProdutoModel atualizarProduto(ProdutoModel produtoModelPapelNovo, Long id){
        ProdutoModel produtoAtualizar = buscarPorId(id);
        produtoAtualizar.setNome(produtoModelPapelNovo.getNome());
        produtoAtualizar.setPreco(produtoModelPapelNovo.getPreco());
        produtoAtualizar.setQuantidade(produtoModelPapelNovo.getQuantidade());
        produtoAtualizar.setAtivo(produtoModelPapelNovo.getAtivo());
        return produtoRepository.save(produtoAtualizar);
    }
}

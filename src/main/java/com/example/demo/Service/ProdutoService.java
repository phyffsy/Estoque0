package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Produto;
import com.example.demo.Repository.ProdutoRepository;

@Service
public class ProdutoService {
	
	
	@Autowired
	private ProdutoRepository repository;
	
	
	public Produto	salvar(Produto produto) {
		return repository.save(produto);
	}
	
	
	public List<Produto> listar() {
		return repository.findAll();
	}
	
	public void deletar(Long id) {
		repository.deleteById(id);
	}
	
	public Optional<Produto> buscarporId(Long id){
		return repository.findById(id);
	}
	
}

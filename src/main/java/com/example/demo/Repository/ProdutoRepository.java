package com.example.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
	

}

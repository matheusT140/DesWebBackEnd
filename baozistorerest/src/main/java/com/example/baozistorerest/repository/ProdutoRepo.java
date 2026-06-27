package com.example.baozistorerest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.baozistorerest.model.Produto;

@Repository
public interface ProdutoRepo extends JpaRepository <Produto, Long>{

}
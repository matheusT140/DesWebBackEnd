package com.example.baozistorerest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.baozistorerest.model.Cliente;

@Repository
public interface ClienteRepo extends JpaRepository <Cliente, Long>{

}
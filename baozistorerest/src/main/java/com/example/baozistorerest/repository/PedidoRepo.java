package com.example.baozistorerest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.baozistorerest.model.Pedido;

@Repository
public interface PedidoRepo extends JpaRepository <Pedido, Long>{

}

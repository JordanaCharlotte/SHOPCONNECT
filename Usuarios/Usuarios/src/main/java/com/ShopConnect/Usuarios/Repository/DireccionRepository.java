package com.ShopConnect.Usuarios.Repository;

import com.ShopConnect.Usuarios.Model.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DireccionRepository extends JpaRepository<Direccion, Long> {
}
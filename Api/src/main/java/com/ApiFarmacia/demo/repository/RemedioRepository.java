package com.ApiFarmacia.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ApiFarmacia.demo.model.Remedio;
@Repository
public interface RemedioRepository extends JpaRepository<Remedio, Long> {
    
}

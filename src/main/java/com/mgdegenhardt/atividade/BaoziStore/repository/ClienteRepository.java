package com.mgdegenhardt.atividade.BaoziStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mgdegenhardt.atividade.BaoziStore.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
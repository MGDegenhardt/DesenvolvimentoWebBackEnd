package com.mgdegenhardt.atividade.BaoziStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mgdegenhardt.atividade.BaoziStore.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
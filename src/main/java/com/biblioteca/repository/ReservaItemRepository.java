package com.biblioteca.repository;
import com.biblioteca.model.ReservaItem; import org.springframework.data.jpa.repository.JpaRepository;
public interface ReservaItemRepository extends JpaRepository<ReservaItem, Integer>{ }
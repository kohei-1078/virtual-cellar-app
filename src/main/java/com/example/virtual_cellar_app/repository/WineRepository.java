package com.example.virtual_cellar_app.repository;

import com.example.virtual_cellar_app.domain.Wine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WineRepository extends JpaRepository<Wine, Long> { }

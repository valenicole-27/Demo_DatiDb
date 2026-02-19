package com.example.demo_datidb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo_datidb.entity.Messaggio;

public interface MessaggioRepository extends JpaRepository<Messaggio, Long> {
}
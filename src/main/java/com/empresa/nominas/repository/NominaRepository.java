package com.empresa.nominas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.empresa.nominas.domain.Nomina;

@Repository
public interface NominaRepository extends JpaRepository<Nomina, String> {
}
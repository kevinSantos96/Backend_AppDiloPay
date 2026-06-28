package com.dilopay.Backend.repo;

import com.dilopay.Backend.model.Ordenes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenRepo extends JpaRepository<Ordenes,Integer> {
}

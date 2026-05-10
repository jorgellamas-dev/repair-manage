package com.repairmanage.repository;

import com.repairmanage.domain.entity.ReparacionHistorial;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReparacionHistorialRepository implements PanacheRepository<ReparacionHistorial> {
}
package com.repairmanage.repository;

import com.repairmanage.domain.entity.ReparacionFoto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReparacionFotoRepository implements PanacheRepository<ReparacionFoto> {
}
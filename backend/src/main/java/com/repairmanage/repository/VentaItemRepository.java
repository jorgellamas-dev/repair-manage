package com.repairmanage.repository;

import com.repairmanage.domain.entity.VentaItem;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VentaItemRepository implements PanacheRepository<VentaItem> {
}
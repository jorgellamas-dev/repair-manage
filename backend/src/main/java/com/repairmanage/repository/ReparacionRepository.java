package com.repairmanage.repository;

import com.repairmanage.domain.entity.Reparacion;
import com.repairmanage.domain.enums.EstadoReparacion;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class ReparacionRepository implements PanacheRepository<Reparacion> {

    public List<Reparacion> buscar(
            EstadoReparacion estado,
            Long clienteId
    ) {

        StringBuilder query = new StringBuilder("1=1");

        Map<String, Object> params = new HashMap<>();

        if (estado != null) {
            query.append(" and estado = :estado");
            params.put("estado", estado);
        }

        if (clienteId != null) {
            query.append(" and cliente.id = :clienteId");
            params.put("clienteId", clienteId);
        }

        return find(query.toString(), params).list();
    }
}
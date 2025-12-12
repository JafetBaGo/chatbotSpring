package com.example.georgiechat.repository;

import com.example.georgiechat.model.ClienteSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteSolicitudRepository extends JpaRepository<ClienteSolicitud, Long> {

    public List<ClienteSolicitud> findAll();
}

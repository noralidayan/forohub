package com.alurachallenge.Forohub.domain.respuesta;

import api.hub.domain.topico.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RespuestaRepository extends JpaRepository<api.hub.domain.respuesta.Respuesta, Long> {
    Page<api.hub.domain.respuesta.Respuesta> findByActiveTrue(Pageable paged);
}
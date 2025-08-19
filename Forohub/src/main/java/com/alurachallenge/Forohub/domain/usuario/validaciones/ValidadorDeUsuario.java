package com.alurachallenge.Forohub.domain.usuario.validaciones;

import api.hub.domain.topico.RegistroTopicoDTO;
import api.hub.domain.usuario.RegistroUsuarioDTO;
import api.hub.domain.usuario.RespuestaUsuarioDTO;

public interface ValidadorDeUsuario<RegistroUsuarioDTO> {

    public void validate(RegistroUsuarioDTO RegistroUsuarioDTO);
}
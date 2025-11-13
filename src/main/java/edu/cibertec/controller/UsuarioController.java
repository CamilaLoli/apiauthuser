package edu.cibertec.controller;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import edu.cibertec.entity.ErrorEntity;
import edu.cibertec.entity.UsuarioEntity;
import edu.cibertec.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "api/v1/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Usuarios", description = "Api de Usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    @ExceptionHandler(ResponseStatusException.class)
    private ResponseEntity<ErrorEntity> capturadorErrores(ResponseStatusException ex) {
        ErrorEntity error = new ErrorEntity();
        error.setStatus(ex.getStatusCode().toString());
        error.setMessage(ex.getReason());
        error.setError(ex.getStatusCode().value());
        HttpStatus statusCode = (HttpStatus) ex.getStatusCode();
        return ResponseEntity.status(statusCode).body(error);
    }

    @Operation(summary = "Registrar Cliente", responses = {
            @ApiResponse(responseCode = "201", description = "Cliente ha sido registrado"),
            @ApiResponse(responseCode = "409", description = "Email ya registrado")

    })
    @PostMapping
    public ResponseEntity<UsuarioEntity> registrarCliente(@RequestBody UsuarioEntity usuario) {
        return ResponseEntity.ok(usuarioService.registrarCliente(usuario));
    }

    @Operation(summary = "Obtener usuario por id", responses = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "404", description = "No encontrado")

    })
    @GetMapping("/{idUsuario}")
    public ResponseEntity<UsuarioEntity> obtenerUsuario(@PathVariable Integer idUsuario) {
        return ResponseEntity.ok(usuarioService.obtenerUsuario(idUsuario));
    }

}

package com.parameta.empleadosapi.controller;

import com.parameta.empleadosapi.dto.EmpleadoRequest;
import com.parameta.empleadosapi.dto.EmpleadoResponse;
import com.parameta.empleadosapi.service.EmpleadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmpleadoResponse crearEmpleado(@Valid @RequestBody EmpleadoRequest request) {
        return empleadoService.crearEmpleado(request);
    }
}
package com.parameta.empleadosapi.service;

import com.parameta.empleadosapi.dto.EmpleadoRequest;
import com.parameta.empleadosapi.dto.EmpleadoResponse;
import com.parameta.empleadosapi.entity.Empleado;
import com.parameta.empleadosapi.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.Period;

@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoResponse crearEmpleado(EmpleadoRequest request) {

        // VALIDAR MAYOR DE EDAD
        Period edad = Period.between(request.getFechaNacimiento(), LocalDate.now());

        if (edad.getYears() < 18) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El empleado debe ser mayor de edad");
        }

        // VALIDAR DUPLICADO
        empleadoRepository.findByNumeroDocumento(request.getNumeroDocumento())
                .ifPresent(e -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "El empleado ya existe con ese documento");
                });

        // CREAR ENTIDAD
        Empleado empleado = Empleado.builder()
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .tipoDocumento(request.getTipoDocumento())
                .numeroDocumento(request.getNumeroDocumento())
                .fechaNacimiento(request.getFechaNacimiento())
                .fechaVinculacion(request.getFechaVinculacion())
                .cargo(request.getCargo())
                .salario(request.getSalario())
                .build();

        empleado = empleadoRepository.save(empleado);

        // CALCULAR EDAD ACTUAL
        Period edadActual = Period.between(empleado.getFechaNacimiento(), LocalDate.now());

        // CALCULAR TIEMPO VINCULACIÓN
        Period tiempo = Period.between(empleado.getFechaVinculacion(), LocalDate.now());

        return EmpleadoResponse.builder()
                .id(empleado.getId())
                .nombres(empleado.getNombres())
                .apellidos(empleado.getApellidos())
                .tipoDocumento(empleado.getTipoDocumento())
                .numeroDocumento(empleado.getNumeroDocumento())
                .fechaNacimiento(empleado.getFechaNacimiento())
                .fechaVinculacion(empleado.getFechaVinculacion())
                .cargo(empleado.getCargo())
                .salario(empleado.getSalario())
                .edadActual(formatearEdad(edadActual))
                .tiempoVinculacion(formatearTiempoVinculacion(tiempo))
                .build();
    }

    private String formatearEdad(Period period) {
        return period.getYears() + " años, "
                + period.getMonths() + " meses, "
                + period.getDays() + " días";
    }

    private String formatearTiempoVinculacion(Period period) {
        return period.getYears() + " años, "
                + period.getMonths() + " meses";
    }
}
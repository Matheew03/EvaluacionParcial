package com.itsqmet.evaluacion1.controller;

import com.itsqmet.evaluacion1.model.Vehiculo;
import com.itsqmet.evaluacion1.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "*")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<Vehiculo>> listarTodos() {
        List<Vehiculo> vehiculos = vehiculoService.listarTodos();
        return ResponseEntity.ok(vehiculos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return vehiculoService.obtenerPorId(id)
                .map(vehiculo -> ResponseEntity.ok((Object) vehiculo))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Vehículo con id " + id + " no encontrado")));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Vehiculo vehiculo, BindingResult result) {
        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }

        Vehiculo nuevo = vehiculoService.guardar(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Vehiculo vehiculoDetalles,
            BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }

        return vehiculoService.obtenerPorId(id)
                .map(vehiculoExistente -> {
                    vehiculoExistente.setModelo(vehiculoDetalles.getModelo());
                    vehiculoExistente.setCategoria(vehiculoDetalles.getCategoria());
                    vehiculoExistente.setDescripcion(vehiculoDetalles.getDescripcion());
                    vehiculoExistente.setPrecioPorDia(vehiculoDetalles.getPrecioPorDia());
                    vehiculoExistente.setUnidadesDisponibles(vehiculoDetalles.getUnidadesDisponibles());

                    Vehiculo actualizado = vehiculoService.guardar(vehiculoExistente);
                    return ResponseEntity.ok((Object) actualizado);
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Vehículo con id " + id + " no encontrado")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return vehiculoService.obtenerPorId(id)
                .map(vehiculo -> {
                    vehiculoService.eliminar(id);
                    return ResponseEntity.ok(Map.of("mensaje", "Vehículo eliminado correctamente"));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Vehículo con id " + id + " no encontrado")));
    }

    @GetMapping("/categoria")
    public ResponseEntity<List<Vehiculo>> buscarPorCategoriaYUnidades(
            @RequestParam String categoria,
            @RequestParam Integer unidades) {
        List<Vehiculo> vehiculos = vehiculoService.buscarPorCategoriaYUnidades(categoria, unidades);
        return ResponseEntity.ok(vehiculos);
    }

    @GetMapping("/precio")
    public ResponseEntity<List<Vehiculo>> buscarPorRangoDePrecio(
            @RequestParam Double min,
            @RequestParam Double max) {
        List<Vehiculo> vehiculos = vehiculoService.buscarPorRangoDePrecio(min, max);
        return ResponseEntity.ok(vehiculos);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Vehiculo>> buscarPorModelo(
            @RequestParam(required = false, defaultValue = "") String modelo) {
        List<Vehiculo> vehiculos = vehiculoService.buscarPorModeloParcial(modelo);
        return ResponseEntity.ok(vehiculos);
    }
}
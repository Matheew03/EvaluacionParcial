package com.itsqmet.evaluacion1.service;

import com.itsqmet.evaluacion1.model.Vehiculo;
import com.itsqmet.evaluacion1.model.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    public List<Vehiculo> listarTodos() {
        return vehiculoRepository.findAll();
    }

    public Optional<Vehiculo> obtenerPorId(Long id) {
        return vehiculoRepository.findById(id);
    }

    public Vehiculo guardar(Vehiculo vehiculo) {
        return vehiculoRepository.save(vehiculo);
    }

    public void eliminar(Long id) {
        vehiculoRepository.deleteById(id);
    }

    public List<Vehiculo> buscarPorCategoriaYUnidades(String categoria, Integer unidades) {
        return vehiculoRepository.findByCategoriaAndUnidadesDisponiblesGreaterThan(categoria, unidades);
    }

    public List<Vehiculo> buscarPorRangoDePrecio(Double min, Double max) {
        return vehiculoRepository.findByPrecioPorDiaBetweenOrderByPrecioPorDiaAsc(min, max);
    }

    public List<Vehiculo> buscarPorModeloParcial(String modelo) {
        return vehiculoRepository.findByModeloContainingIgnoreCase(modelo);
    }
}






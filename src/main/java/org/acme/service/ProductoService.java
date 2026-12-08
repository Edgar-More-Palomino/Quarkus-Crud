package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.acme.entity.Producto;
import org.acme.repository.ProductoRepository;

import java.util.List;

@ApplicationScoped
public class ProductoService {
    @Inject   // Quarkus nos "inyecta" el repositorio ya creado
    ProductoRepository repository;

    public List<Producto> listar() {
        return repository.listAll();
    }

    public Producto buscarPorId(Long id) {
        return repository.findById(id);   // devuelve null si no existe
    }

    @Transactional   // Las operaciones que modifican datos necesitan transacción
    public Producto crear(Producto producto) {
        producto.setId(null);   // aseguramos que sea un registro nuevo
        repository.persist(producto);
        return producto;
    }

    @Transactional
    public Producto actualizar(Long id, Producto datos) {
        Producto existente = repository.findById(id);
        if (existente == null) {
            return null;
        }
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setStock(datos.getStock());
        // No hace falta llamar a "save": como la entidad está gestionada
        // por Hibernate, al terminar la transacción se guarda sola.
        return existente;
    }

    @Transactional
    public boolean eliminar(Long id) {
        return repository.deleteById(id);   // true si existía y se borró
    }
}

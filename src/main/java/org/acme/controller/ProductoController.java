package org.acme.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.entity.Producto;
import org.acme.service.ProductoService;

import java.net.URI;
import java.util.List;

@Path("/productos")                       // URL base: /productos
@Produces(MediaType.APPLICATION_JSON)     // Respondemos en JSON
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoController {

    @Inject
    ProductoService service;

    // GET /productos → listar todos
    @GET
    public List<Producto> listar() {
        return service.listar();
    }

    // GET /productos/1 → buscar por ID
    @GET
    @Path("/{id}")
    public Producto obtenerPorId(@PathParam("id") Long id) {
        Producto producto = service.buscarPorId(id);
        if (producto == null) {
            throw new NotFoundException("Producto con id " + id + " no encontrado");
        }
        return producto;
    }

    // POST /productos → crear (responde 201 Created)
    @POST
    public Response crear(Producto producto) {
        Producto creado = service.crear(producto);
        return Response
                .created(URI.create("/productos/" + creado.getId()))
                .entity(creado)
                .build();
    }

    // PUT /productos/1 → actualizar por ID
    @PUT
    @Path("/{id}")
    public Producto actualizar(@PathParam("id") Long id, Producto producto) {
        Producto actualizado = service.actualizar(id, producto);
        if (actualizado == null) {
            throw new NotFoundException("Producto con id " + id + " no encontrado");
        }
        return actualizado;
    }

    // DELETE /productos/1 → eliminar por ID (responde 204 No Content)
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        boolean eliminado = service.eliminar(id);
        if (!eliminado) {
            throw new NotFoundException("Producto con id " + id + " no encontrado");
        }
        return Response.noContent().build();
    }
}

package br.com.fiap.resource;

import br.com.fiap.models.Usuario;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    private static List<Usuario> usuarios = new ArrayList<>();
    private static AtomicInteger idCounter = new AtomicInteger(1);

    static {
        usuarios.add(new Usuario(1, "João Silva", "joao@email.com", "123456", "11999999999"));
        usuarios.add(new Usuario(2, "Maria Santos", "maria@email.com", "123456", "11888888888"));
    }

    @GET
    public Response listarTodos() {
        return Response.ok(usuarios).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") int id) {
        Usuario usuario = usuarios.stream()
                .filter(u -> u.getIdUsu() == id)
                .findFirst()
                .orElse(null);

        if (usuario != null) {
            return Response.ok(usuario).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Usuário não encontrado")
                    .build();
        }
    }

    @POST
    public Response criar(Usuario usuario) {
        try {
            usuario.setIdUsu(idCounter.getAndIncrement());
            usuarios.add(usuario);
            return Response.status(Response.Status.CREATED).entity(usuario).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro ao criar usuário: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") int id, Usuario usuarioAtualizado) {
        try {
            for (int i = 0; i < usuarios.size(); i++) {
                Usuario usuario = usuarios.get(i);
                if (usuario.getIdUsu() == id) {
                    usuario.setNomeUsu(usuarioAtualizado.getNomeUsu());
                    usuario.setEmailUsu(usuarioAtualizado.getEmailUsu());
                    usuario.setSenhaUsu(usuarioAtualizado.getSenhaUsu());
                    usuario.setCelularUsu(usuarioAtualizado.getCelularUsu());
                    return Response.ok(usuario).build();
                }
            }
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Usuário não encontrado")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro ao atualizar usuário: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int id) {
        try {
            boolean removido = usuarios.removeIf(usuario -> usuario.getIdUsu() == id);
            if (removido) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Usuário não encontrado")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro ao deletar usuário: " + e.getMessage())
                    .build();
        }
    }
}
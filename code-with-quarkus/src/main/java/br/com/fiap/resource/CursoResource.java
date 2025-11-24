package br.com.fiap.resource;

import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dao.CursoDao;
import br.com.fiap.models.Curso;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.Connection;
import java.util.List;

@Path("/cursos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CursoResource {

    @GET
    public Response getAll() {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<Curso> list = new CursoDao(con).buscarTodos();
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao listar cursos: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") int id) {
        try (Connection con = ConnectionFactory.getConnection()) {
            Curso curso = new CursoDao(con).buscarPorId(id);
            if (curso != null) {
                return Response.ok(curso).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Curso não encontrado")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar curso: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response create(Curso curso, @Context UriInfo uriInfo) {
        try (Connection con = ConnectionFactory.getConnection()) {
            CursoDao dao = new CursoDao(con);
            dao.inserir(curso);

            UriBuilder builder = uriInfo.getAbsolutePathBuilder().path(String.valueOf(curso.getIdCurso()));
            return Response.created(builder.build()).entity(curso).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao criar curso: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") int id, Curso curso) {
        try (Connection con = ConnectionFactory.getConnection()) {
            curso.setIdCurso(id);
            boolean atualizado = new CursoDao(con).atualizar(curso);
            if (atualizado) {
                return Response.ok(curso).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Curso não encontrado para atualizar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao atualizar curso: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int id) {
        try (Connection con = ConnectionFactory.getConnection()) {
            boolean deletado = new CursoDao(con).deletar(id);
            if (deletado) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Curso não encontrado para deletar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao deletar curso: " + e.getMessage())
                    .build();
        }
    }
}
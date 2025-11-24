package br.com.fiap.resource;

import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dao.ProfCursoDao;
import br.com.fiap.models.ProfCurso;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.Connection;
import java.util.List;

@Path("/profcurso")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProfCursoResource {

    @GET
    public Response getAll() {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<ProfCurso> list = new ProfCursoDao(con).buscarTodos();
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao listar ProfCurso: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/prof/{fkProf}")
    public Response getByProf(@PathParam("fkProf") int fkProf) {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<ProfCurso> list = new ProfCursoDao(con).buscarPorProf(fkProf);
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar ProfCurso por professor: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/curso/{fkCurso}")
    public Response getByCurso(@PathParam("fkCurso") int fkCurso) {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<ProfCurso> list = new ProfCursoDao(con).buscarPorCurso(fkCurso);
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar ProfCurso por curso: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response create(ProfCurso profCurso, @Context UriInfo uriInfo) {
        try (Connection con = ConnectionFactory.getConnection()) {
            ProfCursoDao dao = new ProfCursoDao(con);

            // Verifica se o relacionamento já existe
            if (dao.existeRelacionamento(profCurso.getFkProf(), profCurso.getFkCurso())) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("Relacionamento já existe")
                        .build();
            }

            dao.inserir(profCurso);

            UriBuilder builder = uriInfo.getAbsolutePathBuilder()
                    .path("prof").path(String.valueOf(profCurso.getFkProf()))
                    .path("curso").path(String.valueOf(profCurso.getFkCurso()));

            return Response.created(builder.build()).entity(profCurso).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao criar ProfCurso: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/prof/{fkProf}/curso/{fkCurso}")
    public Response delete(@PathParam("fkProf") int fkProf, @PathParam("fkCurso") int fkCurso) {
        try (Connection con = ConnectionFactory.getConnection()) {
            ProfCursoDao dao = new ProfCursoDao(con);
            boolean deletado = dao.deletar(fkProf, fkCurso);
            if (deletado) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("ProfCurso não encontrado para deletar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao deletar ProfCurso: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/prof/{fkProf}")
    public Response deletePorProf(@PathParam("fkProf") int fkProf) {
        try (Connection con = ConnectionFactory.getConnection()) {
            ProfCursoDao dao = new ProfCursoDao(con);
            boolean deletado = dao.deletarPorProf(fkProf);
            if (deletado) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Nenhum ProfCurso encontrado para o professor")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao deletar ProfCurso por professor: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/curso/{fkCurso}")
    public Response deletePorCurso(@PathParam("fkCurso") int fkCurso) {
        try (Connection con = ConnectionFactory.getConnection()) {
            ProfCursoDao dao = new ProfCursoDao(con);
            boolean deletado = dao.deletarPorCurso(fkCurso);
            if (deletado) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Nenhum ProfCurso encontrado para o curso")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao deletar ProfCurso por curso: " + e.getMessage())
                    .build();
        }
    }
}
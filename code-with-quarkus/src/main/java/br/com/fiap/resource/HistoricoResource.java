package br.com.fiap.resource;

import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dao.HistoricoDao;
import br.com.fiap.models.Historico;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.Connection;
import java.util.List;

@Path("/historicos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class HistoricoResource {

    @GET
    public Response getAll() {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<Historico> list = new HistoricoDao(con).buscarTodos();
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao listar históricos: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") int id) {
        try (Connection con = ConnectionFactory.getConnection()) {
            Historico historico = new HistoricoDao(con).buscarPorId(id);
            if (historico != null) {
                return Response.ok(historico).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Histórico não encontrado")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar histórico: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/quiz/{fkQuiz}")
    public Response getByQuiz(@PathParam("fkQuiz") int fkQuiz) {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<Historico> list = new HistoricoDao(con).buscarPorQuiz(fkQuiz);
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar históricos por quiz: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response create(Historico historico, @Context UriInfo uriInfo) {
        try (Connection con = ConnectionFactory.getConnection()) {
            HistoricoDao dao = new HistoricoDao(con);
            dao.inserir(historico);

            UriBuilder builder = uriInfo.getAbsolutePathBuilder().path(String.valueOf(historico.getIdHist()));
            return Response.created(builder.build()).entity(historico).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao criar histórico: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") int id, Historico historico) {
        try (Connection con = ConnectionFactory.getConnection()) {
            historico.setIdHist(id);
            boolean atualizado = new HistoricoDao(con).atualizar(historico);
            if (atualizado) {
                return Response.ok(historico).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Histórico não encontrado para atualizar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao atualizar histórico: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int id) {
        try (Connection con = ConnectionFactory.getConnection()) {
            boolean deletado = new HistoricoDao(con).deletar(id);
            if (deletado) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Histórico não encontrado para deletar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao deletar histórico: " + e.getMessage())
                    .build();
        }
    }
}
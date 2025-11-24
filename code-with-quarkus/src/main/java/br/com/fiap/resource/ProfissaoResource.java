package br.com.fiap.resource;

import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dao.ProfissaoDao;
import br.com.fiap.models.Profissao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.Connection;
import java.util.List;

@Path("/profissoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProfissaoResource {

    @GET
    public Response getAll() {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<Profissao> list = new ProfissaoDao(con).buscarTodas();
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao listar profissões: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") int id) {
        try (Connection con = ConnectionFactory.getConnection()) {
            Profissao profissao = new ProfissaoDao(con).buscarPorId(id);
            if (profissao != null) {
                return Response.ok(profissao).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Profissão não encontrada")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar profissão: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/tendencia/{tendencia}")
    public Response getByTendencia(@PathParam("tendencia") String tendencia) {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<Profissao> list = new ProfissaoDao(con).buscarPorTendencia(tendencia);
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar profissões por tendência: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response create(Profissao profissao, @Context UriInfo uriInfo) {
        try (Connection con = ConnectionFactory.getConnection()) {
            ProfissaoDao dao = new ProfissaoDao(con);
            dao.inserir(profissao);

            UriBuilder builder = uriInfo.getAbsolutePathBuilder().path(String.valueOf(profissao.getIdProf()));
            return Response.created(builder.build()).entity(profissao).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao criar profissão: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") int id, Profissao profissao) {
        try (Connection con = ConnectionFactory.getConnection()) {
            profissao.setIdProf(id);
            boolean atualizado = new ProfissaoDao(con).atualizar(profissao);
            if (atualizado) {
                return Response.ok(profissao).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Profissão não encontrada para atualizar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao atualizar profissão: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int id) {
        try (Connection con = ConnectionFactory.getConnection()) {
            boolean deletado = new ProfissaoDao(con).deletar(id);
            if (deletado) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Profissão não encontrada para deletar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao deletar profissão: " + e.getMessage())
                    .build();
        }
    }
}
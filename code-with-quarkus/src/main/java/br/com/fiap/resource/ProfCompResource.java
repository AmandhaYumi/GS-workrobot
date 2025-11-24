package br.com.fiap.resource;

import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dao.ProfCompDao;
import br.com.fiap.models.ProfComp;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.Connection;
import java.util.List;

@Path("/profcomp")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProfCompResource {

    @GET
    public Response getAll() {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<ProfComp> list = new ProfCompDao(con).buscarTodos();
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao listar ProfComp: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/prof/{fkProf}")
    public Response getByProf(@PathParam("fkProf") int fkProf) {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<ProfComp> list = new ProfCompDao(con).buscarPorProf(fkProf);
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar ProfComp por professor: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/competencia/{fkComp}")
    public Response getByCompetencia(@PathParam("fkComp") int fkComp) {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<ProfComp> list = new ProfCompDao(con).buscarPorCompetencia(fkComp);
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar ProfComp por competência: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response create(ProfComp pc, @Context UriInfo uriInfo) {
        try (Connection con = ConnectionFactory.getConnection()) {
            ProfCompDao dao = new ProfCompDao(con);
            dao.inserir(pc);
            UriBuilder builder = uriInfo.getAbsolutePathBuilder().path(String.valueOf(pc.getFkProf()));
            return Response.created(builder.build()).entity(pc).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao inserir ProfComp: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/prof/{fkProf}/competencia/{fkComp}")
    public Response delete(@PathParam("fkProf") int fkProf, @PathParam("fkComp") int fkComp) {
        try (Connection con = ConnectionFactory.getConnection()) {
            ProfCompDao dao = new ProfCompDao(con);
            boolean deletado = dao.deletar(fkProf, fkComp);
            if (deletado) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("ProfComp não encontrado para deletar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao deletar ProfComp: " + e.getMessage())
                    .build();
        }
    }
}

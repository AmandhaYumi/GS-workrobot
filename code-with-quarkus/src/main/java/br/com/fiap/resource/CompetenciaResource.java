package br.com.fiap.resource;

import br.com.fiap.models.Competencia;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Path("/competencias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CompetenciaResource {

    private static List<Competencia> competencias = new ArrayList<>();
    private static AtomicInteger idCounter = new AtomicInteger(1);

    static {
        // CORRIGIDO: Agora com 5 parâmetros (incluindo fkUsu)
        competencias.add(new Competencia(1, "Java", "Programação Java", "Alta", 1));
        competencias.add(new Competencia(2, "Python", "Programação Python", "Alta", 1));
        competencias.add(new Competencia(3, "PHP", "Programação PHP", "Baixa", 2));
    }

    @GET
    public Response listarTodas() {
        return Response.ok(competencias).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") int id) {
        Competencia competencia = competencias.stream()
                .filter(c -> c.getIdComp() == id)
                .findFirst()
                .orElse(null);

        if (competencia != null) {
            return Response.ok(competencia).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Competência não encontrada")
                    .build();
        }
    }

    @GET
    @Path("/tendencia/{tendencia}")
    public Response buscarPorTendencia(@PathParam("tendencia") String tendencia) {
        try {
            // CORRIGIDO: Agora compara String, não Enum
            List<Competencia> resultado = competencias.stream()
                    .filter(c -> c.getTendenciaComp().equalsIgnoreCase(tendencia))
                    .toList();
            return Response.ok(resultado).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Erro ao buscar por tendência: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/usuario/{fkUsu}")
    public Response buscarPorUsuario(@PathParam("fkUsu") int fkUsu) {
        try {
            List<Competencia> resultado = competencias.stream()
                    .filter(c -> c.getFkUsu() == fkUsu)
                    .toList();
            return Response.ok(resultado).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro ao buscar competências do usuário: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response criar(Competencia competencia) {
        try {
            competencia.setIdComp(idCounter.getAndIncrement());
            competencias.add(competencia);
            return Response.status(Response.Status.CREATED).entity(competencia).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro ao criar competência: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") int id, Competencia competenciaAtualizada) {
        try {
            for (int i = 0; i < competencias.size(); i++) {
                Competencia competencia = competencias.get(i);
                if (competencia.getIdComp() == id) {
                    competencia.setNomeComp(competenciaAtualizada.getNomeComp());
                    competencia.setDescricaoComp(competenciaAtualizada.getDescricaoComp());
                    competencia.setTendenciaComp(competenciaAtualizada.getTendenciaComp());
                    competencia.setFkUsu(competenciaAtualizada.getFkUsu()); // CORRIGIDO: Adicionado fkUsu
                    return Response.ok(competencia).build();
                }
            }
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Competência não encontrada")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro ao atualizar competência: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int id) {
        try {
            boolean removido = competencias.removeIf(competencia -> competencia.getIdComp() == id);
            if (removido) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Competência não encontrada")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro ao deletar competência: " + e.getMessage())
                    .build();
        }
    }
}
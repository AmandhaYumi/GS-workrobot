package br.com.fiap.resource;

import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dao.QuizDao;
import br.com.fiap.models.Quiz;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.Connection;
import java.util.List;

@Path("/quizzes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class QuizResource {

    @GET
    public Response getAll() {
        try (Connection con = ConnectionFactory.getConnection()) {
            List<Quiz> list = new QuizDao(con).buscarTodos();
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao listar quizzes: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") int id) {
        try (Connection con = ConnectionFactory.getConnection()) {
            Quiz quiz = new QuizDao(con).buscarPorId(id);
            if (quiz != null) {
                return Response.ok(quiz).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Quiz não encontrado")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao buscar quiz: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response create(Quiz quiz, @Context UriInfo uriInfo) {
        try (Connection con = ConnectionFactory.getConnection()) {
            QuizDao dao = new QuizDao(con);
            dao.inserir(quiz);

            UriBuilder builder = uriInfo.getAbsolutePathBuilder().path(String.valueOf(quiz.getIdQuiz()));
            return Response.created(builder.build()).entity(quiz).build();
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao criar quiz: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") int id, Quiz quiz) {
        try (Connection con = ConnectionFactory.getConnection()) {
            quiz.setIdQuiz(id);
            boolean atualizado = new QuizDao(con).atualizar(quiz);
            if (atualizado) {
                return Response.ok(quiz).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Quiz não encontrado para atualizar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao atualizar quiz: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int id) {
        try (Connection con = ConnectionFactory.getConnection()) {
            boolean deletado = new QuizDao(con).deletar(id);
            if (deletado) {
                return Response.noContent().build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Quiz não encontrado para deletar")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .entity("Erro ao deletar quiz: " + e.getMessage())
                    .build();
        }
    }
}
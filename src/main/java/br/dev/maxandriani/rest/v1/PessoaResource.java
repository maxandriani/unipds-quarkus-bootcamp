package br.dev.maxandriani.rest.v1;

import java.util.List;

import org.jboss.resteasy.reactive.ResponseStatus;

import br.dev.maxandriani.domain.Pessoa;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/v1/pessoas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PessoaResource {
    
    @GET
    public List<Pessoa> listPessoas(@QueryParam("idade") Integer idade) {
        // NUNCA RETORNAR UMA ENTITY NO MUNDO REAL, ISSO É APENAS PARA TESTE
        if (idade != null) {
            return Pessoa.findByIdade(idade);
        }
        return Pessoa.listAll();
    }

    @GET
    @Path("/{pessoaId:long}")
    public Pessoa getPessoaById(@PathParam("pessoaId") Long pessoaId) {
        // NUNCA RETORNAR UMA ENTITY NO MUNDO REAL, ISSO É APENAS PARA TESTE
        return Pessoa.findById(pessoaId);
    }

    @POST
    @ResponseStatus(201)
    @Transactional
    public Pessoa createPessoa(Pessoa pessoa) {
        // NUNCA RETORNAR UMA ENTITY NO MUNDO REAL, ISSO É APENAS PARA TESTE
        pessoa.id = null;
        pessoa.persist();
        return pessoa;
    }

    @PUT
    @Path("/{pessoaId:long}")
    public Pessoa updatePessoa(@PathParam("pessoaId") Long pessoaId, Pessoa pessoa) {
        // NUNCA RETORNAR UMA ENTITY NO MUNDO REAL, ISSO É APENAS PARA TESTE
        Pessoa existingPessoa = Pessoa.findById(pessoaId);
        if (existingPessoa != null) {
            existingPessoa.nome = pessoa.nome;
            existingPessoa.idade = pessoa.idade;
            existingPessoa.persist();
        }
        return existingPessoa;
    }

    @DELETE
    @Path("/{pessoaId:long}")
    public void deletePessoa(@PathParam("pessoaId") Long pessoaId) {
        Pessoa.deleteById(pessoaId);
    }

}

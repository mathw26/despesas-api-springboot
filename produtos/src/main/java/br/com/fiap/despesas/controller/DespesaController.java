package br.com.fiap.despesas.controller;

import br.com.fiap.despesas.model.Despesa;
import br.com.fiap.despesas.service.DespesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/despesas")
public class DespesaController {

    @Autowired //injetar automaticamente uma instância da classe Service gerenciada pelo Spring
    private DespesaService despesaService; //camada responsável pelas regras de negócio e operações CRUD

    //Metodo responsável por criar uma nova Despesa no banco de dados.
    @PostMapping //metodo para quando a requisição for do tipo POST(criar)
    @ResponseStatus(HttpStatus.CREATED) //dá uma resposta pro cliente, e essa resposta é um created(cod 201 (algo foi criado))
    public Despesa salvar(@RequestBody Despesa despesa) {//no corpo da requisição @RequestBody ele coloca um JSON e ai ele vai converter o formato do client e transforma para a Despesa
        return despesaService.salvar(despesa); //depois de criar no banco a Despesa ele retorna e ja converte o formato java pa ra JSON pro cliente ter acesso a esse retorno
    }

    //busca por id
    //sabemos que vai retornar uma Despesa
    @GetMapping("/{id}") //metodo GET para buscar a despesa, e o endereço adicionamos um caminho url colocando o "{id}" que será especificado pelo usuário
                        // e ficaria por exemplo: http://localhost:8080//api/despesas/92
    @ResponseStatus(HttpStatus.OK)//resposta 'Ok' está tudo certo. (cod 200 tudo ok)
    public Despesa buscarPorId(@PathVariable Long id) {
        return despesaService.bucarPorId(id);
    }

    //Listar todos
    @GetMapping //não acrescenta nada na URL, pois o site ao buscar despesa, vai pegar todas e não por um id especifico
    @ResponseStatus(HttpStatus.OK) //sempre colocar os responses.
    public List<Despesa> buscarTodos() {
        return despesaService.buscarTodos();
    }


    //Excluir tudo
    @DeleteMapping("/{id}") //metodo quando a requisição for deletar uma despesa
    @ResponseStatus(HttpStatus.NO_CONTENT) //no_content: não há nada para devolver
    public void excluir(@PathVariable Long id) {
        despesaService.excluir(id);
    }

    //atualizar
    @PutMapping("{id}") //metodo quando a requisição é atualizar
    @ResponseStatus(HttpStatus.OK)
    public Despesa atualizar(@PathVariable Long id, @RequestBody Despesa despesa) { //boa prática atualizar pelo id
        return despesaService.atualizar(id, despesa); //retorna os dados atualizados.
    }


}

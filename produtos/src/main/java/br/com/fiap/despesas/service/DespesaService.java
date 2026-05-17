package br.com.fiap.despesas.service;

import br.com.fiap.despesas.model.Despesa;
import br.com.fiap.despesas.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


//nunca esquecer dessa anotação, pois o spring não sabe que ele deve controlar essa classe.
@Service //fala pro Spring criar e gerenciar essa classe automaticamente no início da aplicação
public class DespesaService {

    //injetar automaticamente uma dependência dentro dessa classe
    @Autowired
    private DespesaRepository despesaRepository; //nessa caso injetando as operações do repository - CRUD Ele já vem com métodos prontos como:
    //save(), findById(), findAll(), deleteById()

    //CREATE
    //um metodo/função publico chamado salvar que retorna uma Despesa e que vai salvar(despesa no banco de dados)
    public Despesa salvar(Despesa despesa) {
        return despesaRepository.save(despesa);
        //boa prática ter esse return para quando a despesa for criada,
        //ele retornar para gente ja com o ID que ele ficou no banco de dados (Através da sequência criada)
    }

    //READ,SELECT - Buscar
    public Despesa bucarPorId(Long id) {
        // O Optional evita retornar null diretamente.
        Optional<Despesa> despesa = despesaRepository.findById(id); //findById() procura uma despesa pelo ID.
        if (despesa.isPresent()) { //verifica if esse objeto Despesa se tem algo presente nele
            return despesa.get();
        } else {
            throw new RuntimeException("Despesa não encontrada!"); // Lança uma exceção/erro caso a despesa não seja encontrado no banco.
        }
    }

    //READ,SELECT all - Busca todas as despesas
    public List<Despesa> buscarTodos() {
        return despesaRepository.findAll();
    }

    public void excluir(Long id) {
        Optional<Despesa> despesa = despesaRepository.findById(id); //busca a despesa no banco
        if (despesa.isPresent()) { //se a despesa existir
            despesaRepository.deleteById(id); //ele exclui
        } else {
            throw new RuntimeException("Despesa já não existente!");
        }
    }

    //UPDATE - atualizar
    public Despesa atualizar(Long id, Despesa despesa) {
        Optional<Despesa> despesaAtualizado = despesaRepository.findById(id);  // Procura a despesa no banco pelo ID
        if (despesaAtualizado.isPresent()) {//se a despesa atual estiver presente
            return despesaRepository.save(despesa);
        } else {
            throw new RuntimeException("Despesa não encontrada!");
        }
    }
}

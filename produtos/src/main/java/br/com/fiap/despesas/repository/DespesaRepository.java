package br.com.fiap.despesas.repository;

import br.com.fiap.despesas.model.Despesa;
import org.springframework.data.jpa.repository.JpaRepository;

// Interface que herda do JpaRepository e fornece operações CRUD prontas para a entidade Despesa.
public interface DespesaRepository extends JpaRepository<Despesa, Long> { //Despesa = entidade gerenciada | Long = tipo da chave primária (ID)
}

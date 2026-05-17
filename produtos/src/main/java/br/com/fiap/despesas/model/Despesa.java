package br.com.fiap.despesas.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity //falamos que essa Classe Despesa é uma entidade la no banco de dados.
@Table(name = "tb_despesas") //nome tabela despesa que vai receber todos esses atributos: id, nome, valor....
public class Despesa {

    @Id //nomeando o "private Long id" com @ID e tornando como chave primaria na tabela
    @GeneratedValue(// como vai ser gerado um valor do id?
            strategy = GenerationType.SEQUENCE, //R: usando uma sequência para gerar o número de id automaticamente, e quem vai ser o gerado dessa sequência?
            generator = "SEQ_DESPESAS" //essa sequência vai se chamar "SEQ_DESPESAS" e posteriormente criar essa sequência no oracle com o mesmo nome
    )
    @SequenceGenerator(
            name = "SEQ_DESPESAS", //name da sequencia usado pelo spring
            sequenceName = "SEQ_DESPESAS", //mesmo nome da sequencia no oracle
            allocationSize = 1 //1 por padrão
    )
    private Long id;

    @Column(length = 100, nullable = false)//criando regras no nome pro oracle (até 100 letras, e não pode ser nulo).
    private String nome;
    private Double valor;

    @Column(name = "data_despesa")//colocando o nome do dataDespesas no oracle como data_fabricacao pois a semantica la é diferente.
    private LocalDate dataDespesa;





    //GETTERS AND SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public LocalDate getDataDespesa() {
        return dataDespesa;
    }

    public void setDataFabricacao(LocalDate dataDespesa) {
        this.dataDespesa = dataDespesa;
    }
}

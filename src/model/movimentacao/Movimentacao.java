package model.movimentacao;

import model.categoria.Categoria;
import model.pessoa.Pessoa;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Movimentacao {

    private Long id;
    private BigDecimal valor;
    private LocalDate dataPagamento;
    private String descricao;
    private Categoria categoria;
    private Pessoa pessoa;
}

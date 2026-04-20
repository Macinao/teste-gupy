package com.vaga.gupy.teste.service;

import com.vaga.gupy.teste.model.Funcionario;

import java.util.List;

public interface PrincipalService {

    byte[] gerarTabela();

    byte[] gerarTabela(List<Funcionario> funcionarios);

    byte[] inserirTodosFuncionarios();

    byte[] deletarJoao();

    byte[] aumetarSalario();

    byte[] separarPorFuncao();

    byte[] imprimirAniversariantes();

    byte[] imprimirMaisVelho();

    byte[] imprimirOrdemAlfabetica();

    byte[] imprimirTotalSalarios();

    byte[] imprimirTotalSalariosMinimo();

    void resetar();
}

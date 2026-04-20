package com.vaga.gupy.teste.repository;

import com.vaga.gupy.teste.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface FuncionarioRepository extends JpaRepository <Funcionario, String> {

    @Modifying
    @Query("UPDATE Funcionario f SET f.salario = f.salario * :fator")
    void atualizarSalarios(@Param("fator") BigDecimal fator);

    @Query("SELECT f FROM Funcionario f WHERE MONTH(f.dataNascimento) BETWEEN 10 AND 12")
    List<Funcionario> buscarAniversariantes();

    Funcionario findTopByOrderByDataNascimentoAsc();

    List<Funcionario> findAllByOrderByNomeAsc();

    @Query("SELECT COALESCE(SUM(f.salario), 0) FROM Funcionario f")
    BigDecimal somarSalarios();

}

package com.vaga.gupy.teste.service.implement;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.vaga.gupy.teste.model.Funcionario;
import com.vaga.gupy.teste.repository.FuncionarioRepository;
import com.vaga.gupy.teste.service.PrincipalService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Transactional
@Service
@RequiredArgsConstructor
public class PrincipalServiceImpl implements PrincipalService {

    private final FuncionarioRepository repository;

    @Override
    public byte[] gerarTabela() {

        List<Funcionario> funcionarios = repository.findAll();

        ByteArrayOutputStream fluxoSaida = new ByteArrayOutputStream();

        PdfWriter escritorPdf = new PdfWriter(fluxoSaida);
        PdfDocument documentoPdf = new PdfDocument(escritorPdf);
        Document documento = new Document(documentoPdf);

        documento.add(new Paragraph("Lista de Funcionários\n\n"));

        float[] largurasColunas = {150, 120, 100, 150};
        Table tabela = new Table(largurasColunas);

        tabela.addCell("Nome");
        tabela.addCell("Data de Nascimento");
        tabela.addCell("Salário");
        tabela.addCell("Função");

        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Funcionario funcionario : funcionarios) {

            String salarioFormatado = String.format(
                    java.util.Locale.forLanguageTag("pt-BR"),
                    "%,.2f",
                    funcionario.getSalario()
            );

            tabela.addCell(funcionario.getNome());
            tabela.addCell(funcionario.getDataNascimento().format(formatadorData));
            tabela.addCell("R$ " + salarioFormatado);
            tabela.addCell(funcionario.getFuncao());
        }

        documento.add(tabela);
        documento.close();

        return fluxoSaida.toByteArray();
    }

    @Override
    public byte[] gerarTabela(List<Funcionario> funcionarios) {

        ByteArrayOutputStream fluxoSaida = new ByteArrayOutputStream();

        PdfWriter escritorPdf = new PdfWriter(fluxoSaida);
        PdfDocument documentoPdf = new PdfDocument(escritorPdf);
        Document documento = new Document(documentoPdf);

        documento.add(new Paragraph("Lista de Funcionários\n\n"));

        float[] largurasColunas = {150, 120, 100, 150};
        Table tabela = new Table(largurasColunas);

        tabela.addCell("Nome");
        tabela.addCell("Data de Nascimento");
        tabela.addCell("Salário");
        tabela.addCell("Função");

        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Funcionario funcionario : funcionarios) {

            String salarioFormatado = String.format(
                    java.util.Locale.forLanguageTag("pt-BR"),
                    "%,.2f",
                    funcionario.getSalario()
            );

            tabela.addCell(funcionario.getNome());
            tabela.addCell(funcionario.getDataNascimento().format(formatadorData));
            tabela.addCell("R$ " + salarioFormatado);
            tabela.addCell(funcionario.getFuncao());
        }

        documento.add(tabela);
        documento.close();

        return fluxoSaida.toByteArray();
    }

    @Override
    public byte[] inserirTodosFuncionarios() {

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        return gerarTabela(repository.saveAll(funcionarios));
    }

    @Override
    public byte[] deletarJoao() {

        repository.deleteById("João");

        return gerarTabela();
    }

    @Override
    public byte[] aumetarSalario() {

        repository.atualizarSalarios(new BigDecimal(("1.10")));

        return gerarTabela();
    }

    @Override
    public byte[] separarPorFuncao() {
        List<Funcionario> listaFuncionarios = repository.findAll();

        Map<String, List<Funcionario>> agrupados =
                listaFuncionarios.stream()
                        .collect(Collectors.groupingBy(Funcionario::getFuncao));

        ByteArrayOutputStream fluxoSaida = new ByteArrayOutputStream();

        PdfWriter escritorPdf = new PdfWriter(fluxoSaida);
        PdfDocument documentoPdf = new PdfDocument(escritorPdf);
        Document documento = new Document(documentoPdf);

        documento.add(new Paragraph("Funcionários agrupados por função\n\n"));

        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Map.Entry<String, List<Funcionario>> grupo : agrupados.entrySet()) {

            String funcao = grupo.getKey();
            List<Funcionario> funcionarios = grupo.getValue();

            documento.add(new Paragraph("Função: " + funcao + "\n"));

            float[] largurasColunas = {150, 120, 100};
            Table tabela = new Table(largurasColunas);

            tabela.addCell("Nome");
            tabela.addCell("Data de Nascimento");
            tabela.addCell("Salário");

            for (Funcionario funcionario : funcionarios) {

                String salarioFormatado = String.format(
                        java.util.Locale.forLanguageTag("pt-BR"),
                        "%,.2f",
                        funcionario.getSalario()
                );

                tabela.addCell(funcionario.getNome());
                tabela.addCell(funcionario.getDataNascimento().format(formatadorData));
                tabela.addCell("R$ " + salarioFormatado);
            }

            documento.add(tabela);
            documento.add(new Paragraph("\n"));
        }

        documento.close();

        return fluxoSaida.toByteArray();
    }

    @Override
    public byte[] imprimirAniversariantes() {

        return gerarTabela(repository.buscarAniversariantes());

    }

    @Override
    public byte[] imprimirMaisVelho() {

        Funcionario maisVelho = repository.findTopByOrderByDataNascimentoAsc();

        ByteArrayOutputStream fluxoSaida = new ByteArrayOutputStream();

        PdfWriter escritorPdf = new PdfWriter(fluxoSaida);
        PdfDocument documentoPdf = new PdfDocument(escritorPdf);
        Document documento = new Document(documentoPdf);

        documento.add(new Paragraph("Funcionário com maior idade\n\n"));

        int idade = Period
                .between(maisVelho.getDataNascimento(), LocalDate.now())
                .getYears();

        documento.add(new Paragraph("Nome: " + maisVelho.getNome()));
        documento.add(new Paragraph("Idade: " + idade + " anos"));

        documento.close();

        return fluxoSaida.toByteArray();
    }

    @Override
    public byte[] imprimirOrdemAlfabetica() {
        return gerarTabela(repository.findAllByOrderByNomeAsc());
    }

    @Override
    public byte[] imprimirTotalSalarios() {

        BigDecimal totalSalarios = repository.somarSalarios();

        ByteArrayOutputStream fluxoSaida = new ByteArrayOutputStream();

        PdfWriter escritorPdf = new PdfWriter(fluxoSaida);
        PdfDocument documentoPdf = new PdfDocument(escritorPdf);
        Document documento = new Document(documentoPdf);

        documento.add(new Paragraph("Resumo de Salários\n\n").setBold().setFontSize(16));

        String totalFormatado = String.format(
                java.util.Locale.forLanguageTag("pt-BR"),
                "%,.2f",
                totalSalarios
        );

        float[] colunas = {300};
        Table tabela = new Table(colunas);

        tabela.addHeaderCell("Total dos Salários");
        tabela.addCell("R$ " + totalFormatado);

        documento.add(tabela);

        documento.close();

        return fluxoSaida.toByteArray();
    }

    @Override
    public byte[] imprimirTotalSalariosMinimo() {
        List<Funcionario> funcionarios = repository.findAll();

        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        ByteArrayOutputStream fluxoSaida = new ByteArrayOutputStream();

        PdfWriter escritorPdf = new PdfWriter(fluxoSaida);
        PdfDocument documentoPdf = new PdfDocument(escritorPdf);
        Document documento = new Document(documentoPdf);

        documento.add(new Paragraph("Salários Mínimos por Funcionário\n\n")
                .setBold()
                .setFontSize(16));

        float[] colunas = {150, 150, 150};
        Table tabela = new Table(colunas);

        tabela.addHeaderCell("Nome");
        tabela.addHeaderCell("Salário");
        tabela.addHeaderCell("Qtd. Salários Mínimos");

        for (Funcionario funcionario : funcionarios) {

            BigDecimal qtdSalariosMinimos = funcionario.getSalario()
                    .divide(salarioMinimo, 2, RoundingMode.HALF_UP);

            String salarioFormatado = String.format(
                    java.util.Locale.forLanguageTag("pt-BR"),
                    "%,.2f",
                    funcionario.getSalario()
            );

            tabela.addCell(funcionario.getNome());
            tabela.addCell("R$ " + salarioFormatado);
            tabela.addCell(qtdSalariosMinimos.toString());
        }

        documento.add(tabela);
        documento.close();

        return fluxoSaida.toByteArray();
    }

    @Override
    public void resetar() {
        repository.deleteAll();
    }
}

package com.vaga.gupy.teste.controller;

import com.vaga.gupy.teste.service.implement.PrincipalServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teste")
@RequiredArgsConstructor
public class PrincipalController {

    private final PrincipalServiceImpl service;

    @GetMapping("/imprimir")
    ResponseEntity<byte[]> imprimirTabela() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.gerarTabela());
    }

    @PostMapping("/inserir")
    ResponseEntity<byte[]> inserirFuncionarios() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.CREATED)
                .headers(headers).body(service.inserirTodosFuncionarios());
    }

    @DeleteMapping("/deletar")
    ResponseEntity<byte[]> deletarJoao() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.deletarJoao());
    }

    @PutMapping("/aumeto")
    ResponseEntity<byte[]> aumetoSalario() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.aumetarSalario());
    }

    @GetMapping("/funcoes")
    ResponseEntity<byte[]> imprimirPorFuncao() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.separarPorFuncao());
    }

    @GetMapping("/aniversario")
    ResponseEntity<byte[]> imprimirAniversariantes() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.imprimirAniversariantes());
    }

    @GetMapping("/mais-velho")
    ResponseEntity<byte[]> imprimirMaisVelho() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.imprimirMaisVelho());
    }

    @GetMapping("/ordem-alfabetica")
    ResponseEntity<byte[]> imprimirOrdemAlfabetica() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.imprimirOrdemAlfabetica());
    }

    @GetMapping("/salarios")
    ResponseEntity<byte[]> imprimirTotalSalarios() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.imprimirTotalSalarios());
    }

    @GetMapping("/salarios-minimo")
    ResponseEntity<byte[]> imprimirTotalSalariosMinimo() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "nota_fiscal.pdf");

        return ResponseEntity.status(HttpStatus.OK)
                .headers(headers).body(service.imprimirTotalSalariosMinimo());
    }

    @DeleteMapping("/resetar")
    public ResponseEntity<Void> resetar() {

        service.resetar();

        return ResponseEntity.noContent().build(); // 204
    }
}

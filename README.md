# 📄 Teste Prático — Sistema de Funcionários (Spring Boot)

Este projeto foi desenvolvido como solução para um teste prático de programação, com o objetivo de demonstrar habilidades em modelagem orientada a objetos, manipulação de dados, uso de APIs REST e geração de relatórios em PDF. A aplicação foi construída utilizando **Java com Spring Boot**, integrando uma camada de persistência com **Spring Data JPA** e uma interface simples baseada em **HTML e JavaScript** para interação via navegador.

A estrutura do sistema é baseada em duas entidades principais: `Pessoa`, que contém os atributos nome e data de nascimento, e `Funcionario`, que herda de `Pessoa` e adiciona informações de salário e função. A aplicação implementa uma série de regras de negócio propostas no desafio, incluindo inserção de dados, remoção de registros, atualização de salários, agrupamentos e consultas específicas.

Para executar o projeto, basta clonar o repositório, importar em uma IDE de sua preferência (como IntelliJ IDEA ou Eclipse) e executar a classe principal `TesteApplication`. Após a inicialização do servidor, a aplicação estará disponível no endereço:


A interface web disponibiliza um painel de ações que permite executar todas as funcionalidades do sistema de forma simples. As operações incluem inserção de funcionários, remoção do funcionário "João", aplicação de aumento salarial de 10%, geração de relatórios completos, agrupamento por função, listagem de aniversariantes, identificação do funcionário mais velho, ordenação alfabética, cálculo do total de salários e análise de quantos salários mínimos cada funcionário recebe.

Os dados são apresentados ao usuário por meio de relatórios em PDF gerados dinamicamente com a biblioteca **iText**, exibidos diretamente no navegador. As informações seguem padrões de formatação apropriados, como datas no formato `dd/MM/yyyy` e valores monetários com separação de milhar e decimal no padrão brasileiro.

A aplicação também expõe endpoints REST para cada uma das operações, permitindo integração com outros sistemas ou testes via ferramentas como Postman ou Swagger (quando aplicável). As rotas seguem boas práticas de design REST, utilizando métodos HTTP apropriados como GET, POST, PUT e DELETE.

No que diz respeito às funcionalidades implementadas, o sistema cobre integralmente os requisitos propostos no teste, incluindo:
- Inserção inicial dos funcionários
- Remoção de registros específicos
- Atualização de salários com base percentual
- Agrupamento de dados por função
- Filtragem por critérios de data (aniversariantes)
- Ordenação e agregações (como soma de salários)
- Cálculo proporcional em relação ao salário mínimo

As principais tecnologias utilizadas neste projeto são:
- **Java 21**
- **Spring Boot**
- **Spring Data JPA**
- **Hibernate**
- **iText PDF**
- **HTML + JavaScript (frontend leve)**

Este projeto foi desenvolvido com foco em clareza, organização e aderência às boas práticas de desenvolvimento, servindo como uma demonstração prática de construção de aplicações backend com exposição de serviços e geração de relatórios.

Para testar todas as funcionalidades, basta executar a aplicação e acessar a interface web no navegador.

Acesso: http://localhost:8080/index.html

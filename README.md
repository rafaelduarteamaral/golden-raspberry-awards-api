# Golden Raspberry Awards API

API RESTful desenvolvida em Quarkus + Java 21 para importar a lista de filmes do Golden Raspberry Awards a partir do CSV e expor o produtor com menor e maior intervalo entre premios consecutivos na categoria "Pior Filme".

## Arquitetura

O projeto foi organizado em camadas para manter o dominio desacoplado da infraestrutura:

- `api`: camada HTTP com os recursos REST.
- `application`: casos de uso e portas de entrada/saida.
- `domain`: modelos e regras de negocio.
- `infrastructure`: persistencia JPA/H2 e leitura do CSV.
- `bootstrap`: carga inicial dos dados ao subir a aplicacao.

## Stack

- Java 21
- Quarkus
- Hibernate ORM with Panache
- H2 em memoria
- JUnit 5 + RestAssured para testes de integracao

## Como executar

Este ambiente possui mais de um JDK instalado. Para garantir a execucao em Java 21, configure o `JAVA_HOME` antes de rodar os comandos:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
```

Inicie a aplicacao em modo desenvolvimento:

```bash
mvn quarkus:dev
```

A API ficara disponivel em:

- `GET http://localhost:8080/producers/intervals`

Exemplo de resposta:

```json
{
  "min": [
    {
      "producer": "Joel Silver",
      "interval": 1,
      "previousWin": 1990,
      "followingWin": 1991
    }
  ],
  "max": [
    {
      "producer": "Matthew Vaughn",
      "interval": 13,
      "previousWin": 2002,
      "followingWin": 2015
    }
  ]
}
```

## Como rodar os testes de integracao

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
mvn test
```

## Regras atendidas

- Importacao automatica do arquivo CSV ao iniciar a aplicacao
- Persistencia em banco H2 em memoria
- Endpoint RESTful nivel 2 de maturidade de Richardson
- Apenas testes de integracao
- Documentacao de execucao e testes

# Stream API: Empresas e Funcionários

Exercício em Java sobre manipulação funcional de coleções em memória com a Stream API, sem laços `for` nos métodos de processamento.

## Modelo

- `TipoContrato`: enum com `CLT`, `PJ` e `ESTAGIO`.
- `Funcionario`: nome, data de nascimento, salário e contrato. A idade é calculada a partir da data de nascimento.
- `Empresa`: nome e lista de funcionários.

## Métodos (`DepartamentoPessoal`)

| Método | O que faz |
|---|---|
| `filtrarSalario` | Retorna os funcionários de todas as empresas nascidos entre 1975 e 1985 (inclusive) com salário menor ou igual a R$ 3.000,00. |
| `somarPares` | Recebe uma lista de inteiros e retorna a soma dos números pares. |
| `maioresSalariosCltJovens` | Retorna os 30 maiores salários de funcionários CLT com menos de 25 anos, em ordem decrescente. |

## Como executar

Execute a classe `Main`, que monta 90 funcionários em duas empresas e imprime o resultado dos três métodos.

## Tecnologias

- Java 16 ou superior
- Stream API (`flatMap`, `filter`, `sorted`, `limit`, `mapToInt`)

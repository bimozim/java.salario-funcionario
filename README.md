# Calculadora de Salário de Funcionários

Programa de console desenvolvido em Java 21 para praticar lógica de programação e cálculos com valores monetários.

## Funcionalidades

- Cadastro temporário de 1 a 100 funcionários durante a execução.
- Entrada do nome, salário-base, quantidade de horas extras, bônus e descontos.
- Cálculo do valor de horas extras com adicional de 50%.
- Exibição de salário bruto e valor após os descontos.
- Validação de números e valores informados.
- Formatação dos resultados em reais (R$).

## Requisitos

JDK 21 ou superior.

## Como executar

```bash
git clone https://github.com/bimozim/java.salario-funcionario.git
cd java.salario-funcionario
javac -encoding UTF-8 CalculadoraSalario.java
java CalculadoraSalario
```

## Exemplo de cálculo

| Informação | Valor |
| --- | ---: |
| Funcionário | Ana |
| Salário-base | R$ 2.200,00 |
| Horas extras | 10 |
| Bônus | R$ 100,00 |
| Descontos | R$ 150,00 |
| Horas extras (10 × R$ 15,00) | R$ 150,00 |
| Salário bruto | R$ 2.450,00 |
| Total após descontos | R$ 2.300,00 |

## Regras adotadas

O exercício considera **220 horas mensais** para calcular o valor da hora e **adicional de 50%** para as horas extras. Esses valores são premissas didáticas fixas, não uma regra universal para todos os contratos.

Os descontos são digitados manualmente. O programa **não calcula INSS, IRRF, FGTS, férias ou 13º salário**, não gera folha oficial e não representa uma solução de conformidade trabalhista. Os dados são usados somente durante a execução e não são armazenados.

## Tecnologias

Java 21, `Scanner`, `BigDecimal`, estruturas condicionais, laços e métodos.

Projeto de estudo, sem dependências externas.

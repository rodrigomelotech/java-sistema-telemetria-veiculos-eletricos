# Sistema de Telemetria de Veículos Elétricos

## Sobre o projeto

Projeto desenvolvido em Java como atividade acadêmica, com o objetivo de aplicar conceitos fundamentais da Programação Orientada a Objetos (POO) na construção de um sistema de telemetria para uma frota de veículos elétricos.

A aplicação simula o consumo de bateria de dois tipos de veículos: uma van elétrica e uma bicicleta elétrica, considerando diferentes taxas de consumo por quilômetro percorrido.

## Conceitos aplicados

- **Abstração:** utilização de uma classe abstrata `Veiculo` para representar características comuns aos veículos.
- **Herança:** reutilização de atributos e métodos da superclasse `Veiculo` pelas classes `VanEletrica` e `BicicletaEletrica`.
- **Encapsulamento:** controle de acesso ao atributo `autonomiaBateria` por meio de métodos getters e setters.
- **Polimorfismo:** sobrescrita do método `registrarViagem()` nas subclasses, permitindo comportamentos específicos para cada veículo.
- **Construtores:** inicialização dos atributos dos objetos.

## Estrutura do projeto

```text
telemetria/
├── Main.java
├── Veiculo.java
├── VanEletrica.java
└── BicicletaEletrica.java
```

## Regras de negócio

- A bateria dos veículos deve permanecer entre 0% e 100%.
- A van elétrica consome 0,5 ponto percentual de bateria por quilômetro percorrido.
- A bicicleta elétrica consome 0,2 ponto percentual de bateria por quilômetro percorrido.
- O nível de bateria é atualizado após cada viagem.

## Execução

A classe `Main` instancia os veículos, simula uma viagem de 50 quilômetros para cada um e apresenta os respectivos níveis finais de bateria.

## Saída do programa

```text
Van elétrica - distância percorrida: 50.0 km | bateria resultante: 75.0%
Bicicleta elétrica - distância percorrida: 50.0 km | bateria resultante: 90.0%
Nível final de bateria da van: 75.0%
Nível final de bateria da bicicleta: 90.0%
```

### Análise dos resultados

- **Van elétrica:** inicia com 100% de bateria e consome 25 pontos percentuais após percorrer 50 km, terminando com 75%.
- **Bicicleta elétrica:** inicia com 100% de bateria e consome 10 pontos percentuais no mesmo percurso, terminando com 90%.

Os resultados demonstram a aplicação de diferentes regras de consumo de bateria conforme a categoria do veículo.

## Tecnologias utilizadas

- Java
- Programação Orientada a Objetos (POO)

## Contexto acadêmico

Atividade desenvolvida no curso de bacharelado em Engenharia de Software, com foco na aplicação prática dos conceitos de abstração, encapsulamento, herança e polimorfismo em Java.

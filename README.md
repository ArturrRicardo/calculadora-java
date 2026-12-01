# Calculadora em Java

Calculadora de console feita em Java com menu interativo, tratamento de erros e exceção personalizada.

## Funcionalidades
- Soma, subtração, multiplicação e divisão (números decimais)
- Menu em loop até o usuário escolher sair
- Tratamento de divisão por zero (`DivisaoPorZeroException`)
- Tratamento de entrada inválida (letras no lugar de números)

## Estrutura do projeto
```
src/
├── application/   → Main (menu e interação com o usuário)
├── entities/      → Calculadora (lógica das operações)
└── exceptions/    → DivisaoPorZeroException
```

## Como executar
1. Clone o repositório:
   `git clone https://github.com/ArturrRicardo/calculadora-java.git`
2. Abra a pasta no IntelliJ IDEA
3. Execute a classe `Main` (pacote `application`)

## Demonstração
![Demonstração](docs/demo.png)

## Tecnologias
- Java
- IntelliJ IDEA

## Conceitos praticados
POO, packages, exceções personalizadas, `try/catch`, `switch`, laço `while`.

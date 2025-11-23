# Pet Wash Machine

Simples simulação de uma máquina de banho para pets em Java.

## Visão geral
Projeto Java que modela o comportamento de uma máquina de banho para pets. Permite abastecer água/shampoo, colocar/remover pet, executar banho e verificar níveis.

## Estrutura do projeto
- `main/Project.java` — Classe com menu interativo e execução do programa.
- `washmachine/Info.java` — Classe que encapsula o estado e as operações da máquina.

## Requisitos
- JDK 11+ instalado
- Git (para versionamento)
- (Opcional) IDE como IntelliJ IDEA, Eclipse ou VS Code

## Como compilar e executar (linha de comando)
1. Na raiz do projeto:
```bash
# compilar
javac -d out src/main/java/main/Project.java src/main/java/washmachine/Info.java

# executar
java -cp out main.Project

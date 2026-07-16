# Kata FizzBuzz - TDD en Java

🔗 [Ver este repositorio en GitHub](https://github.com/lcortes89/kata-java-tdd-fizzbuzz)

## Descripción del ejercicio

Este ejercicio consiste en implementar la  kata FizzBuzz en Java, aplicando la metodología TDD (Test-Driven Development): primero se escribe un test que falla, después el código mínimo para que pase, y por último se limpia el código sin romper los tests (ciclo rojo-verde-refactor).

La clase `FizzBuzz` está testeada con JUnit 5 y Hamcrest, y su cobertura de tests se midió con JaCoCo.

## Enunciado

Escribe un programa que imprima los números del 1 al 100 aplicando las siguientes normas:

**Etapa 1**

- Devuelve `Fizz` si el número es divisible por 3.
- Devuelve `Buzz` si el número es divisible por 5.
- Devuelve `FizzBuzz` si el número es divisible por 3 y por 5.
- Devuelve el mismo número si no se cumple nada de lo anterior.

**Etapa 2**

- Devuelve `Fizz` si el número es divisible por 3 o si contiene un 3 (ej.: `Fizz` si el número es 534).
- Devuelve `Buzz` si el número es divisible por 5 o si contiene un 5 (ej.: `Buzz` si el número es 25).

## Diagrama de clase

La clase `FizzBuzz` no tiene atributos y expone un único método público, `convert`, que recibe un número entero y devuelve el resultado según las reglas del enunciado. La comprobación de cada regla se separa en dos métodos privados, `isFizz` e `isBuzz`, para mantener el código legible y con responsabilidades separadas.

```mermaid
classDiagram
    class FizzBuzz {
        +convert(number: int) String
        -isFizz(number: int) boolean
        -isBuzz(number: int) boolean
    }
```

## Testing

Siguiendo el ciclo rojo-verde-refactor, la clase `FizzBuzz` quedó cubierta con 10 tests, verificando todos los escenarios del enunciado (Etapa 1 y Etapa 2):

| Test | Entrada | Resultado esperado |
|---|---|---|
| `returns_the_number_as_string_when_not_multiple_of_3_or_5` | 1 | `1` |
| `returns_fizz_when_number_is_multiple_of_3` | 3 | `Fizz` |
| `returns_buzz_when_number_is_multiple_of_5` | 5 | `Buzz` |
| `returns_fizzbuzz_when_number_is_multiple_of_3_and_5` | 15 | `FizzBuzz` |
| `returns_fizz_when_number_contains_digit_3` | 13 | `Fizz` |
| `returns_buzz_when_number_contains_digit_5` | 52 | `Buzz` |
| `returns_fizzbuzz_when_number_contains_digit_3_and_5` | 53 | `FizzBuzz` |

![Tests en verde](./assets/images/vitest.png)

## Cobertura de tests

Reporte generado con JaCoCo tras ejecutar `mvn test`. El informe HTML se genera en `target/site/jacoco/index.html`.

La clase `FizzBuzz` alcanza el 100% de cobertura, tanto en instrucciones como en ramas (branches).

![Cobertura de tests con JaCoCo](./assets/images/test_jacoco.png)

## Estructura de carpetas del repositorio

```
kata-java-tdd-fizzbuzz/
├── assets/
│   └── images/
│       ├── diagram_uml.png
│       ├── test_jacoco.png
│       └── vitest.png
├── src/
│   ├── main/java/luisa/fizzbuzz/
│   │   ├── App.java
│   │   └── FizzBuzz.java
│   └── test/java/luisa/fizzbuzz/
│       ├── AppTest.java
│       └── FizzBuzzTest.java
├── .gitignore
├── pom.xml
└── README.md
```

## Cómo reproducir el proyecto

### Requisitos previos

- [JDK 21](https://adoptium.net/) instalado
- Apache Maven (o usar el que trae integrado tu IDE)
- [Git](https://git-scm.com/downloads) para clonar el repositorio


El reporte de cobertura se genera en `target/site/jacoco/index.html`, se abre directamente en el navegador.

## Tecnologías

- Java 21
- Apache Maven
- JUnit 5
- Hamcrest
- JaCoCo
- Visual Studio Code
- Git / GitHub
- Markdown / Mermaid

## Recursos

- [The FizzBuzz Kata - Coding Dojo](https://codingdojo.org/kata/FizzBuzz/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Test-Driven Development - Martin Fowler](https://martinfowler.com/bliki/TestDrivenDevelopment.html)
- [Mermaid - Class Diagrams](https://mermaid.js.org/syntax/classDiagram.html)

## Autora

**[Luisa María Cortés](https://github.com/lcortes89)**
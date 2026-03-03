package ex08;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Massa de dados
        List<Pessoa> pessoas = Arrays.asList(
            new Pessoa("Ana", "Engenheira"),
            new Pessoa("Carlos", "Professor"),
            new Pessoa("Beatriz", "Designer"),
            new Pessoa("Daniel", "Médico")
        );

        System.out.println("--- Objetos Originais ---");
        // Imprime as referências de memória ou toString padrão se não sobrescrito
        pessoas.forEach(p -> System.out.println(p.getDescricao()));

        // OBJETIVO: Mapear para descrição e Juntar em uma única String
        String resultadoFinal = pessoas.stream()
            // 1. Transforma Pessoa em String (extrai a descrição)
            .map(Pessoa::getDescricao)
            
            // 2. Coleta tudo em uma única String, separando por vírgula e espaço
            .collect(Collectors.joining(", "));

        System.out.println("\n--- Resultado Concatenado (Joining) ---");
        System.out.println(resultadoFinal);
    }
}

package ex06;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Massa de dados
        List<Cliente> clientes = Arrays.asList(
            new Cliente("Lucas", 17),
            new Cliente("Mariana", 25),
            new Cliente("Roberto", 42),
            new Cliente("Julia", 31),
            new Cliente("Pedro", 15),
            new Cliente("Fernanda", 19)
        );

        System.out.println("--- Lista Original ---");
        clientes.forEach(System.out::println);

        // OBJETIVO 1: Lista intermediária (Filtrar Maiores de 18)
        // Obs: Usei > 18. Se fosse "maior ou igual", seria >= 18.
        List<Cliente> maioresDe18 = clientes.stream()
            .filter(c -> c.getIdade() > 18)
            .collect(Collectors.toList());

        System.out.println("\n--- 1. Clientes Maiores de 18 Anos ---");
        maioresDe18.forEach(System.out::println);

        // OBJETIVO 2: Contar clientes com mais de 30 anos
        // O .count() retorna um long e encerra o stream
        long qtdAcima30 = clientes.stream()
            .filter(c -> c.getIdade() > 30)
            .count();

        System.out.println("\n--- 2. Estatística (Count) ---");
        System.out.println("Quantidade de clientes acima de 30 anos: " + qtdAcima30);

        // OBJETIVO 3: Transformar a lista de Clientes em lista de Nomes
        List<String> apenasNomes = clientes.stream()
            .map(Cliente::getNome)
            .collect(Collectors.toList());

        System.out.println("\n--- 3. Apenas os Nomes (Map) ---");
        System.out.println(apenasNomes);
    }
}
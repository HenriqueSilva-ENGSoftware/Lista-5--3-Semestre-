package ex03;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Alice", 30, "Gerente", 5000.0));
        funcionarios.add(new Funcionario("Bob", 25, "Analista", 3000.0));
        funcionarios.forEach(System.out::println);

      Map<String, List<Funcionario>> funcionariosPorCargo = funcionarios.stream()
            .collect(Collectors.groupingBy(Funcionario::getCargo));

        System.out.println("--- 1. Funcionários Agrupados por Cargo ---");
        funcionariosPorCargo.forEach((cargo, lista) -> {
            System.out.println(cargo + ": " + lista);
        });

        // OBJETIVO 2: Lista apenas com os nomes (List<String>)
        List<String> apenasNomes = funcionarios.stream()
            .map(Funcionario::getNome) // getNome vem da classe Pessoa
            .collect(Collectors.toList());

        System.out.println("\n--- 2. Lista de Nomes ---");
        System.out.println(apenasNomes);

        // OBJETIVO 3: Média salarial por cargo (Map<String, Double>)
        // Aqui usamos um Collector "downstream": depois de agrupar, ele calcula a média
        Map<String, Double> mediaSalarialPorCargo = funcionarios.stream()
            .collect(Collectors.groupingBy(
                Funcionario::getCargo, 
                Collectors.averagingDouble(Funcionario::getSalario)
            ));

        System.out.println("\n--- 3. Média Salarial por Cargo ---");
        mediaSalarialPorCargo.forEach((cargo, media) -> {
            System.out.printf("Cargo: %s | Média: R$ %.2f%n", cargo, media);
        });
    }
}

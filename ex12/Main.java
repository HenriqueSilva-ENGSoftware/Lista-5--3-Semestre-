package ex12;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Massa de dados
        List<Funcionario> funcionarios = Arrays.asList(
            new Funcionario("Alice", 8000.00, "TI"),
            new Funcionario("Bob", 4500.00, "RH"),
            new Funcionario("Carol", 8500.00, "TI"),
            new Funcionario("David", 5000.00, "Vendas"),
            new Funcionario("Eve", 9000.00, "TI"),
            new Funcionario("Frank", 4800.00, "RH")
        );

        System.out.println("--- Lista Original ---");
        funcionarios.forEach(System.out::println);

        // OBJETIVO 1 e 2: Filtrar TI e Aplicar Aumento de 10%
        // O map cria uma NOVA instância (não altera a lista original 'funcionarios')
        List<Funcionario> timeTiComAumento = funcionarios.stream()
            .filter(f -> "TI".equals(f.getDepartamento()))
            .map(f -> new Funcionario(
                f.getNome(), 
                f.getSalario() * 1.10, // Aumento de 10%
                f.getDepartamento()
            ))
            .collect(Collectors.toList());

        System.out.println("\n--- Funcionários de TI (Com 10% de aumento) ---");
        timeTiComAumento.forEach(System.out::println);

        // OBJETIVO 3: Total de Salários por Departamento (GroupingBy + Summing)
        // Vamos usar a lista original para ver o total de TODOS os departamentos
        Map<String, Double> folhaSalarialPorDepto = funcionarios.stream()
            .collect(Collectors.groupingBy(
                Funcionario::getDepartamento,
                Collectors.summingDouble(Funcionario::getSalario)
            ));

        System.out.println("\n--- Folha Salarial Total por Departamento (Lista Original) ---");
        folhaSalarialPorDepto.forEach((depto, total) -> {
            System.out.println(depto + ": R$ " + String.format("%.2f", total));
        });
    }
}

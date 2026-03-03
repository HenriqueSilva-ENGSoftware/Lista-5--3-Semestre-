package ex10;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Criando a massa de dados
        List<Vendedor> vendedores = Arrays.asList(
            new Vendedor("Ana", 12500.00),     // > 10k
            new Vendedor("Bruno", 8000.00),    // < 10k (Fora)
            new Vendedor("Carlos", 15000.00),  // > 10k (Maior)
            new Vendedor("Daniela", 9500.00),  // < 10k (Fora)
            new Vendedor("Eduardo", 10100.00)  // > 10k (Menor dos filtrados)
        );

        System.out.println("--- Lista Original ---");
        vendedores.forEach(System.out::println);

        // OBJETIVO 1: Criar lista intermediária (Vendas > 10.000)
        // Precisamos dessa lista "física" para reutilizar nas próximas etapas
        List<Vendedor> vendedoresTop = vendedores.stream()
            .filter(v -> v.getTotalVendas() > 10000.00)
            .collect(Collectors.toList());
            
        // OBJETIVO 2: Criar lista apenas com NOMES (usando map)
        List<String> nomesTop = vendedoresTop.stream()
            .map(Vendedor::getNome)
            .collect(Collectors.toList());

        System.out.println("\n--- Nomes dos Vendedores (> 10k) ---");
        System.out.println(nomesTop);

        // OBJETIVO 3: Maior venda (MaxBy)
        // Nota: maxBy retorna um Optional<Vendedor>
        Optional<Vendedor> melhorVendedor = vendedoresTop.stream()
            .collect(Collectors.maxBy(Comparator.comparingDouble(Vendedor::getTotalVendas)));

        // OBJETIVO 4: Menor venda (MinBy) entre os filtrados
        Optional<Vendedor> piorDosMelhores = vendedoresTop.stream()
            .collect(Collectors.minBy(Comparator.comparingDouble(Vendedor::getTotalVendas)));

        System.out.println("\n--- Estatísticas dos Filtrados ---");
        
        melhorVendedor.ifPresent(v -> 
            System.out.println("Maior Venda: " + v.getNome() + " com R$ " + v.getTotalVendas()));
            
        piorDosMelhores.ifPresent(v -> 
            System.out.println("Menor Venda (acima de 10k): " + v.getNome() + " com R$ " + v.getTotalVendas()));
    }
}

package ex09;

import java.util.*;
import java.util.stream.Collectors;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        // Criando a lista (simulando retorno do banco de dados)
        List<Produto> listaProdutos = Arrays.asList(
            new Produto(101, "Monitor 24pol", 850.00),
            new Produto(102, "Teclado Mecânico", 250.00),
            new Produto(103, "Mouse Gamer", 120.00),
            new Produto(104, "Headset RGB", 300.00)
        );

        System.out.println("--- Lista Original (List) ---");
        listaProdutos.forEach(System.out::println);

        // OBJETIVO: Converter List<Produto> -> Map<Integer, Produto>
        Map<Integer, Produto> mapaProdutos = listaProdutos.stream()
            .collect(Collectors.toMap(
                Produto::getId,  // 1. Key Mapper: O ID será a chave do mapa
                p -> p           // 2. Value Mapper: O próprio objeto será o valor
            ));

        System.out.println("\n--- Mapa Convertido (Acesso rápido pelo ID) ---");
        // Iterando sobre o Map para demonstrar
        mapaProdutos.forEach((id, produto) -> {
            System.out.println("Chave (ID): " + id + " -> Valor: " + produto.getNome());
        });

        // Teste de busca rápida (O(1))
        int idBusca = 102;
        Produto encontrado = mapaProdutos.get(idBusca);
        System.out.println("\nBuscando ID 102 diretamente: " + foundInfo(encontrado));
    }

    // Método auxiliar apenas para formatação
    private static String foundInfo(Produto p) {
        return (p != null) ? p.toString() : "Não encontrado";
    }
}
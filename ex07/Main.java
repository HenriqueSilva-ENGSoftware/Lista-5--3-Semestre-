package ex07;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Criando a lista de produtos
        List<Produto> produtos = Arrays.asList(
            new Produto("TV 4K", 2500.00),
            new Produto("Cabo HDMI", 25.00),
            new Produto("Soundbar", 800.00),
            new Produto("Controle Remoto", 50.00),
            new Produto("Console de Videogame", 3500.00)
        );

        System.out.println("--- Lista Original ---");
        produtos.forEach(System.out::println);

        // OBJETIVO 1: Criar lista intermediária apenas com NOMES
        List<String> nomesProdutos = produtos.stream()
            .map(Produto::getNome)
            .collect(Collectors.toList());

        System.out.println("\n--- 1. Apenas Nomes (Map) ---");
        System.out.println(nomesProdutos);

        // OBJETIVO 2: Encontrar o MAIOR valor (Produto mais caro)
        // Usamos maxBy com um Comparator que olha o preço
        Optional<Produto> produtoMaisCaro = produtos.stream()
            .collect(Collectors.maxBy(Comparator.comparingDouble(Produto::getPreco)));

        // OBJETIVO 3: Encontrar o MENOR valor (Produto mais barato)
        // Usamos minBy com o mesmo Comparator
        Optional<Produto> produtoMaisBarato = produtos.stream()
            .collect(Collectors.minBy(Comparator.comparingDouble(Produto::getPreco)));

        System.out.println("\n--- 2. Extremos (Max e Min) ---");
        
        // Como o resultado é um Optional, usamos ifPresent para imprimir com segurança
        produtoMaisCaro.ifPresent(p -> System.out.println("Mais Caro: " + p));
        produtoMaisBarato.ifPresent(p -> System.out.println("Mais Barato: " + p));
    } 
    
}

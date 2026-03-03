package ex05;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Criando a lista de produtos
        List<Produto> produtos = Arrays.asList(
            new Produto("Notebook", 3500.00),
            new Produto("Mouse", 50.00),
            new Produto("Teclado Mecânico", 250.00),
            new Produto("Monitor", 1200.00),
            new Produto("Cadeira Gamer", 800.00)
        );

        System.out.println("--- Lista de Produtos ---");
        produtos.forEach(System.out::println);

        // OBJETIVO 1: Lista intermediária apenas com os preços
        // Transformamos Stream<Produto> em List<Double>
        List<Double> listaPrecos = produtos.stream()
            .map(Produto::getPreco)
            .collect(Collectors.toList());

        System.out.println("\n--- 1. Lista Intermediária de Preços ---");
        System.out.println(listaPrecos);

        // OBJETIVO 2: Somar os preços
        // O summingDouble recebe a função que extrai o valor a ser somado
        double valorTotal = produtos.stream()
            .collect(Collectors.summingDouble(Produto::getPreco));

        // OBJETIVO 3: Calcular a média
        // O averagingDouble faz a soma e divide pela contagem automaticamente
        double mediaPreco = produtos.stream()
            .collect(Collectors.averagingDouble(Produto::getPreco));

        System.out.println("\n--- Estatísticas ---");
        System.out.printf("Valor Total (Soma): R$ %.2f%n", valorTotal);
        System.out.printf("Preço Médio: R$ %.2f%n", mediaPreco);
    }
}
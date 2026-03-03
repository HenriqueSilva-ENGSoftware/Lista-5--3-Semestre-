package ex13;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Criando a massa de dados
        // Note que coloquei dois livros com o mesmo preço (40.00) 
        // para testar o critério de desempate pelo Autor
        List<Livro> livros = Arrays.asList(
            new Livro("Java Profundo", "Carlos Silva", 89.90),
            new Livro("Algoritmos Básicos", "Ana Souza", 40.00),
            new Livro("Estrutura de Dados", "Beatriz Lima", 40.00), // Mesmo preço, autor diferente
            new Livro("Design Patterns", "Eduardo Gamma", 120.00),
            new Livro("Clean Code", "Robert Martin", 95.00)
        );

        System.out.println("--- Lista Original ---");
        livros.forEach(System.out::println);

        // OBJETIVO: Ordenar (Preço -> Autor), Extrair Títulos e Juntar Strings
        String resultadoFormatado = livros.stream()
            // 1. Ordenação Composta
            // Primeiro critério: Preço Crescente (do menor para o maior)
            // Segundo critério (thenComparing): Autor Crescente (alfabética)
            .sorted(Comparator.comparingDouble(Livro::getPreco)
                              .thenComparing(Livro::getAutor))
            
            // 2. Transformação: De Stream<Livro> para Stream<String> (apenas títulos)
            .map(Livro::getTitulo)
            
            // 3. Redução: Junta todas as Strings separando por " | "
            .collect(Collectors.joining(" | "));

        System.out.println("\n--- Resultado Final (String Única) ---");
        System.out.println(resultadoFormatado);
    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
     List <itemLoja> produtos = new ArrayList<>(Arrays.asList(
        new Eletronico(1, "Notebook", 2500.0),
        new Roupa(2, "Camiseta", 50.0),
        new Eletronico(3, "Smartphone", 1500.0),
        new Roupa(4, "Jaqueta de Couro", 350.00),
        new Roupa(5, "Meias", 15.00),
        new Eletronico(6, "Fone de Ouvido", 200.00)
     ));
    System.out.println("Lista Original");
    produtos.forEach(System.out::println);

    List<String> nomesProdutosCaros = produtos.stream()
            // 1. Filtra produtos com preço acima de 100.00
            .filter(produto -> produto.getPreco() > 100.00)
            // 2. Converte (mapeia) o objeto ItemLoja para String (apenas o nome)
            .map(itemLoja::getNome)
            // 3. Coleta o resultado em uma nova lista
            .collect(Collectors.toList());

        System.out.println("\n--- Produtos acima de R$ 100,00 (Apenas Nomes) ---");
        nomesProdutosCaros.forEach(System.out::println);   
    
    
    
    }




}

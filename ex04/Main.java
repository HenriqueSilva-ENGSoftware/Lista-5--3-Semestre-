package ex04;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Criando a lista de pedidos (com Cliente e Valor)
        List<Pedido> pedidos = Arrays.asList(
            new Pedido(101, "João Silva", 250.50),
            new Pedido(102, "Maria Oliveira", 499.90),
            new Pedido(103, "Pedro Santos", 120.00),
            new Pedido(104, "Ana Costa", 850.00)
        );

        System.out.println("--- Lista Original (Entidades Completas) ---");
        pedidos.forEach(System.out::println);

        // OBJETIVO: Converter List<Pedido> para List<PedidoDTO>
        List<PedidoDTO> listaDTOs = pedidos.stream()
            // Transformação: Pega o pedido 'p' e cria um 'new PedidoDTO'
            .map(p -> new PedidoDTO(p.getId(), p.getValorTotal()))
            .collect(Collectors.toList());

        System.out.println("\n--- Lista Transformada (Apenas DTOs) ---");
        // Perceba que o nome do cliente não existe mais nesta lista
        listaDTOs.forEach(System.out::println);
    }
}
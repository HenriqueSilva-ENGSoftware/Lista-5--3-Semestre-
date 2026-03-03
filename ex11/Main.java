package ex11;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Criando a massa de dados
        List<Pedido> pedidos = Arrays.asList(
            new Pedido(1, "João", "Pago"),
            new Pedido(2, "Maria", "Pendente"),
            new Pedido(3, "Pedro", "Cancelado"),
            new Pedido(4, "Ana", "Pago"),
            new Pedido(5, "Lucas", "Pendente"),
            new Pedido(6, "Carla", "Pago")
        );

        System.out.println("--- Todos os Pedidos ---");
        pedidos.forEach(p -> System.out.println(p + " - " + p.getStatus()));

        // OBJETIVO 1: Criar lista intermediária (Apenas "Pago")
        // Usamos filter para descartar o resto e ficar só com os pagos
        List<Pedido> pedidosPagos = pedidos.stream()
            .filter(p -> "Pago".equals(p.getStatus()))
            .collect(Collectors.toList());

        System.out.println("\n--- 1. Lista Filtrada (Apenas 'Pago') ---");
        pedidosPagos.forEach(System.out::println);

        // OBJETIVO 2: Agrupar por Status
        // O groupingBy cria um Map<String, List<Pedido>>
        // Chave: O Status ("Pago", "Pendente", etc)
        // Valor: A Lista de objetos Pedido que tem aquele status
        Map<String, List<Pedido>> pedidosPorStatus = pedidos.stream()
            .collect(Collectors.groupingBy(Pedido::getStatus));

        System.out.println("\n--- 2. Mapa Agrupado (GroupingBy) ---");
        // Iterando sobre o Map para mostrar as categorias
        pedidosPorStatus.forEach((status, lista) -> {
            System.out.println("Status: " + status);
            System.out.println("  -> " + lista);
        });
    }
}

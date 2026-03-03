package ex04;

class PedidoDTO {
    private int id;
    private double valorTotal;

    public PedidoDTO(int id, double valorTotal) {
        this.id = id;
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {
        return "DTO [ID: " + id + " | Valor: R$ " + valorTotal + "]";
    }
}
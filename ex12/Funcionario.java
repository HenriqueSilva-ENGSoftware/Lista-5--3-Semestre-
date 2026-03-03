package ex12;

class Funcionario {
    private String nome;
    private double salario;
    private String departamento;

    public Funcionario(String nome, double salario, String departamento) {
        this.nome = nome;
        this.salario = salario;
        this.departamento = departamento;
    }

    public String getNome() { return nome; }
    public double getSalario() { return salario; }
    public String getDepartamento() { return departamento; }

    @Override
    public String toString() {
        return String.format("%s (%s) - R$ %.2f", nome, departamento, salario);
    }
}
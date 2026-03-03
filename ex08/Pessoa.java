package ex08;

class Pessoa implements Descritivel {
    private String nome;
    private String profissao;

    public Pessoa(String nome, String profissao) {
        this.nome = nome;
        this.profissao = profissao;
    }

    @Override
    public String getDescricao() {
        return nome + " (" + profissao + ")";
    }
}
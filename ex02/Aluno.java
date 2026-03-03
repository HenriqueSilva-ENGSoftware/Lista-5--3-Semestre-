package ex02;

class Aluno {
    public String nome;
    public double nota;
    public int idade;

    public Aluno(String nome, double nota, int idade) {
        this.nome = nome;
        this.nota = nota;
        this.idade = idade;
    }

    public String getNome () {
        return nome;
    }
    public double getNota () {
        return nota;
    }
    public int getIdade () {
        return idade;
    }

    @Override
    public String toString() {
        return "Aluno{" + "nome='" + nome + '\'' + ", nota=" + nota + ", idade=" + idade +'}';
    }
    
}

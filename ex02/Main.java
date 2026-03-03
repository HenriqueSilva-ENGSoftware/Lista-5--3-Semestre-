package ex02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main (String[] args) {
        List<Aluno> alunos = new ArrayList<>(Arrays.asList(
            new Aluno("João", 8.5, 20),
            new Aluno("Maria", 9.0, 22),
            new Aluno("Pedro", 7.5, 19),
            new Aluno("Ana", 6.0, 21),
            new Aluno("Lucas", 8.0, 23)
        ));
        System.out.println("Lista Original");
        alunos.forEach(System.out::println);

        
        List<String> nomesAlunosAprovados = alunos.stream()
            // 1. Filtra alunos com nota acima de 7.0
            .filter(aluno -> aluno.getNota() > 7.0)
            // 2. Converte (mapeia) o objeto Aluno para String (apenas o nome)
            .map(Aluno::getNome)
            // 3. Coleta o resultado em uma nova lista
            .collect(Collectors.toList());

        System.out.println("Nomes dos alunos aprovados:");
        nomesAlunosAprovados.forEach(System.out::println);
       
    }
}

package view.agregacao;


import java.util.ArrayList;
import java.util.List;

public class Turma {

    public List<Alunos> alunos = new ArrayList<>();


    public void AdicionarAluno(Alunos aluno) {
        alunos.add(aluno);
        System.out.println("Aluno adicionado com sucesso");

    }
}

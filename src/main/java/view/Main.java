package view;

import view.agregacao.Alunos;
import view.agregacao.Turma;
import view.associacao.Curso;
import view.associacao.Professor;
import view.composicao.Aluno;
import view.interfaceAplicacation.IAvaliacao;
import view.interfaceAplicacation.Prova;
import view.interfaceAplicacation.Trabalho;

public class Main {
    public static void main(String[] args) {

        //Associação
        Curso curso = new Curso();
        Professor professor = new Professor();

        professor.VinculoCurso(curso);


        //Agregação
        Alunos aluno1 = new Alunos();
        Alunos aluno2 = new Alunos();
        Alunos aluno3 = new Alunos();

        Turma turma = new Turma();
        turma.AdicionarAluno(aluno1);
        turma.AdicionarAluno(aluno2);
        turma.AdicionarAluno(aluno3);

        //Composição
        Aluno aluno = new Aluno();

        //Interface
        IAvaliacao prova = new Prova(23,32);
        IAvaliacao trabalho = new Trabalho(25,32);

        prova.avaliar();
        trabalho.avaliar();

    }
}



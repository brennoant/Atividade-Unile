package unile;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.matricular(new DisciplinaGraduacao(List.of(8.0, 6.0, 7.5)));     
        aluno.matricular(new DisciplinaEspecializacao(List.of('B', 'D', 'A'))); 
        aluno.exibirResultados();
    }
}

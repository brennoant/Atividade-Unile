package unile;

import java.util.List;

public class DisciplinaGraduacao extends Disciplina {
    private List<Double> notas;

    public DisciplinaGraduacao(List<Double> notas) {
        this.notas = notas;
    }

    @Override
    public boolean isAprovado() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        double media = soma / notas.size();
        return media >= 7.0;
    }
}

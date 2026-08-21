package unile;

import java.util.List;

public class DisciplinaEspecializacao extends Disciplina {
    private List<Character> conceitos;

    public DisciplinaEspecializacao(List<Character> conceitos) {
        this.conceitos = conceitos;
    }

    @Override
    public boolean isAprovado() {
        for (char conceito : conceitos) {
            if (conceito == 'D') {
                return false;
            }
        }
        return true;
    }
}

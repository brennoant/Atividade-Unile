package unile;

import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private List<Disciplina> disciplinas = new ArrayList<>();

    public void matricular(Disciplina d) {
        disciplinas.add(d);
    }

    public void exibirResultados() {
        for (Disciplina d : disciplinas) {
            System.out.println(d.isAprovado() ? "Aprovado" : "Reprovado");
        }
    }
}

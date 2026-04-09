package CadastroDeAlunos;

public class RelatorioAprovados {

    public Aluno[] filtrarAprovados(Aluno[] alunos){
        int count = 0;

        for (Aluno a : alunos) {
            if (a.result()) {
                count++;
            }
        }

        Aluno[] aprovados = new Aluno[count];
        int index = 0;

        for (Aluno a : alunos) {
            if (a.result()) {
                aprovados[index] = a;
                index++;
            }
        }

        return aprovados;
    }
}

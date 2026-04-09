package CadastroDeAlunos;

public class RelatorioRA {

    public void ordenarPorRA(Aluno[] alunos) {

        for (int i = 0; i < alunos.length - 1; i++) {
            int maior = i;

            for (int j = i + 1; j < alunos.length; j++) {
                if (alunos[j].getRa() > alunos[maior].getRa()) {
                    maior = j;
                }
            }

            Aluno temp = alunos[i];
            alunos[i] = alunos[maior];
            alunos[maior] = temp;
        }
    }
}




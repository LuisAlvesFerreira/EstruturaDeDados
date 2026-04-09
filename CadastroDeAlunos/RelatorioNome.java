package CadastroDeAlunos;

public class RelatorioNome {

    public void ordenarPorNome(Aluno[] alunos) {
        for (int i = 0; i < alunos.length - 1; i++) {
            int menor = i;

            for (int j = i + 1; j < alunos.length; j++) {
                if (alunos[j].getNome().compareTo(alunos[menor].getNome()) < 0) {
                    menor = j;
                }
            }

            Aluno temp = alunos[i];
            alunos[i] = alunos[menor];
            alunos[menor] = temp;
        }
    }
}
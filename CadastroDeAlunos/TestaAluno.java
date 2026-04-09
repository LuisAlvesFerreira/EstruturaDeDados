package CadastroDeAlunos;
import java.util.Scanner;
import static CadastroDeAlunos.CadastraAluno.cadastrarAluno;

public class TestaAluno {

    public static int menu(Scanner sc) {
        System.out.println("Digite a opção desejada:");
        System.out.println("\n1-Cadastrar aluno");
        System.out.println("2-Relatório por nome");
        System.out.println("3-Relatório por RA");
        System.out.println("4-Aprovados");
        System.out.println("5-Sair");

        return Integer.parseInt(sc.nextLine());
    }

    public static void exibir(Aluno[] alunos) {
        if (alunos.length == 0) {
            System.out.println("Nenhum aluno encontrado.");
            return;
        }

        for (Aluno a : alunos) {
            System.out.println(a);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CadastraAluno cadastro = new CadastraAluno();
        RelatorioNome ordenadorNome = new RelatorioNome();
        RelatorioRA ordenadorRA = new RelatorioRA();
        RelatorioAprovados relatorio = new RelatorioAprovados();

        int opcao;

        do {
            opcao = menu(sc);

            Aluno[] vetor;

            switch (opcao) {
                case 1:
                    cadastrarAluno(cadastro, sc);
                    break;

                case 2:
                    vetor = cadastro.getLista().toArray(new Aluno[0]);
                    ordenadorNome.ordenarPorNome(vetor);
                    exibir(vetor);
                    break;

                case 3:
                    vetor = cadastro.getLista().toArray(new Aluno[0]);
                    ordenadorRA.ordenarPorRA(vetor);
                    exibir(vetor);
                    break;

                case 4:
                    vetor = cadastro.getLista().toArray(new Aluno[0]);
                    Aluno[] aprovados = relatorio.filtrarAprovados(vetor);
                    ordenadorNome.ordenarPorNome(aprovados);
                    exibir(aprovados);
                    break;

                case 5:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        sc.close();
    }
}
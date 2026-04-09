package CadastroDeAlunos;

public class Aluno{
    private String nome;
    private int ra, idade;
    private char sexo;
    private double media;
    private boolean resultado;
    private String aprovacao;

    public Aluno() {

    }

    public Aluno(String nome, int ra, int idade, char sexo, double media) {
        this.nome = nome;
        this.ra = ra;
        this.idade = idade;
        this.sexo = sexo;
        this.media = media;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getRa() {
        return ra;
    }

    public void setRa(int ra) {
        this.ra = ra;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    public boolean getResultado() {
        return resultado;
    }
    public void setResultado(boolean resultado) {
        this.resultado = resultado;
    }

    public boolean isResultado() {
        return resultado;
    }

    public String getAprovacao() {
        return aprovacao;
    }

    public void setAprovacao(String aprovacao) {
        this.aprovacao = aprovacao;
    }

    public boolean result(){
        if(this.media >= 6){
            this.resultado = true;
        } else{
            this.resultado = false;
        }
        return this.resultado;
    }
    public String aprovar(){
        if(resultado){
            this.aprovacao = "Aprovado";
        }else{
            this.aprovacao = "Reprovado";
        }
        return this.aprovacao;
    }


    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", ra=" + ra +
                ", idade=" + idade +
                ", sexo=" + sexo +
                ", media=" + media +
                ", resultado=" + aprovacao +
                '}';
    }
}
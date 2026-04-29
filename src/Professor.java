public class Professor extends Pessoa{
    private String especialidade;
    private String numeroFuncionario;

    public Professor(String nome, int idade, String especialidade, String numeroFuncionario) {
        super(nome, idade);
        this.especialidade = especialidade;
        this.numeroFuncionario = numeroFuncionario;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getNumeroFuncionario() {
        return numeroFuncionario;
    }

    public void setNumeroFuncionario(String numeroFuncionario) {
        this.numeroFuncionario = numeroFuncionario;
    }

    @Override
    public String toString() {
        return super.toString()+" " +
                "especialidade: '" + especialidade + '\'' +
                ", numeroFuncionario: '" + numeroFuncionario + '\'' ;
    }
}

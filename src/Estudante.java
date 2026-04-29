public class Estudante extends Pessoa{

    private String mec;
    private String curso;

    public Estudante(String nome, int idade, String mec, String curso) {
        super(nome, idade);
        this.mec = mec;
        this.curso = curso;
    }

    public String getMec() {
        return mec;
    }

    public void setMec(String mec) {
        this.mec = mec;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public String toString() {
        return super.toString() + "mec: '" + mec + "\' curso: '" + curso + '\'';
    }
}

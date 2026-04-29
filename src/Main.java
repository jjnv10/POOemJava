//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Estudante estudante = new Estudante("Joaquim", 35, "00012", "Informática");
       Professor professor = new Professor("Ventura", 24, "Matematica", "00012");

        System.out.printf("%-15s %-7s %-10s %-15s%n",
                "Estudante", "Idade", "MEC", "Curso");
        System.out.printf("%-15s %-7d %-10s %-15s%n",
                estudante.getNome(),
                estudante.getIdade(),
                estudante.getMec(),
                estudante.getCurso());

        System.out.printf("%-15s %-10s %-10s %-15s%n",
                "Professor", "Idade", "NIF", "Especialidade");

        System.out.printf("%-15s %-10s %-10s %-15s%n",
                professor.getNome(), professor.getIdade(), professor.getNumeroFuncionario(),
                professor.getEspecialidade());
    }
}
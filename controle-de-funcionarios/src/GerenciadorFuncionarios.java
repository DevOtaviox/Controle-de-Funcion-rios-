import java.util.HashMap;

public class GerenciadorFuncionarios {

    public Funcionario adicionarFuncionario(int id, String nome, double salario) {
        return new Funcionario(id, nome, salario);
    }

    public void exibirFuncionarios(HashMap<Integer, Funcionario> funcionarios) {
        funcionarios.forEach((id, funcionario) -> IO.println("ID: " + id + "\n" +
                "Nome: " + funcionario.getNome() + "\n" +
                "Salário: " + funcionario.getSalario() + "\n"));
    }

    public void removerFuncionario(HashMap<Integer, Funcionario> funcionarios, int id) {
        funcionarios.remove(id);
    }
}

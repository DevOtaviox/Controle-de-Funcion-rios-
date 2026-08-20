import java.util.HashMap;

void main(){
    GerenciadorFuncionarios gerenciador = new GerenciadorFuncionarios();
    HashMap<Integer, Funcionario> funcionarios = new HashMap<>();

    int option;

    do {
        //Exibe o menu principal
        IO.println("Menu Principal");
        IO.println("1 - Adicionar Funcionários");
        IO.println("2 - Remover funcionário pelo ID");
        IO.println("3 - Exibir todos os funcionários cadastrados");
        IO.println("0 - Sair");
        String input = IO.readln("Escolha uma opção: ");
        option = Integer.parseInt(input);

        switch (option) {
            case 1:
                IO.println("\n");
                String input_id = IO.readln("Insira o ID do funcionário: ");
                int id = Integer.parseInt(input_id);
                String nome = IO.readln("Insira o nome do funcionário: ");
                String input_salario = IO.readln("Insira o salário do funcionário: ");
                double salario = Integer.parseInt(input_salario);

                funcionarios.put(id, gerenciador.adicionarFuncionario(id, nome, salario));

                gerenciador.exibirFuncionarios(funcionarios);
                break;

            case 2:
                IO.println("\n");
                input_id = IO.readln("Insira o ID do funcionário a ser removido: ");
                id = Integer.parseInt(input_id);

                gerenciador.removerFuncionario(funcionarios, id);

                IO.println("Funcionário removido com sucesso!");

                break;

            case 3:
                IO.println("\n");
                gerenciador.exibirFuncionarios(funcionarios);
                break;

            case 0:
                IO.println("Encerrando o sistema.");
                break;

            default:
                IO.println("Opção inválida, tente novamente.");
        }
    } while (option != 0);
}
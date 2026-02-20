import java.util.Scanner;

// Classe responsável por controlar o fluxo do menu.
class CadastroPessoas {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SistemaCadastro sistema = new SistemaCadastro(); // Instância responsável por gerenciar os clientes cadastrados

        int opcaoMenu = 0;
        String cpfDigitado;
        Pessoa pessoaEncontrada = null;

        //Loop principal do sistema
        while (opcaoMenu != 4) {
            System.out.println("1. Cadastro | 2. Clientes | 3. Buscar Cliente | 4. Sair ");
            opcaoMenu = scanner.nextInt();
            scanner.nextLine();

            if (opcaoMenu == 1) {
                String nome;
                int idade;
                String cpf;
                String telefone;
                String email;

                System.out.print("Nome completo: ");
                nome = scanner.nextLine();
                System.out.print("Idade: ");
                idade = scanner.nextInt();
                scanner.nextLine();
                System.out.print("CPF: ");
                cpf = scanner.nextLine();
                System.out.print("Telefone: ");
                telefone = scanner.nextLine();
                System.out.print("Email: ");
                email = scanner.nextLine();

                System.out.println("\nCadastro realizado com sucesso!");
                System.out.println("Nome: " + nome);
                System.out.println("Idade: " + idade);
                System.out.println("CPF: " + cpf);
                System.out.println("Telefone: " + telefone);
                System.out.println("Email: " + email);

                Pessoa cliente = new Pessoa(nome, idade, cpf, telefone, email); // Instancia um objeto Pessoa para armazenar os dados
                sistema.adicionarCliente(cliente); // Adiciona o cliente cadastrado à lista de clientes do sistema
            } else if (opcaoMenu == 2) {
                sistema.listarClientes(); // Lista todos os clientes cadastrados no sistema
            } else if (opcaoMenu == 3) {
                System.out.println("Digite o CPF");
                cpfDigitado = scanner.nextLine();
                pessoaEncontrada = sistema.buscarPessoa(cpfDigitado);
                 if (pessoaEncontrada != null){
                     pessoaEncontrada.mostrarDados();
                 } else {
                     System.out.println("Cliente não encontrado");
                 }
            }else if (opcaoMenu == 4) {
                System.out.println("Programa encerrado.");

                }else {
                System.out.println("Opção invalida.");
            }

        }
        scanner.close();
    }
}

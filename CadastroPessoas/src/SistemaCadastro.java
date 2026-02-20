import java.util.ArrayList;

// Classe responsável por gerenciar, adicionar, buscar e listar.
public class SistemaCadastro {
    private ArrayList<Pessoa> clientes = new ArrayList<>();

    public void adicionarCliente(Pessoa cliente) {
        clientes.add(cliente);
    }

    public void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Pessoa p : clientes) {
                p.mostrarDados();
            }
        }
    }

    public Pessoa buscarPessoa(String cpfDigitado){
        for (Pessoa cliente : clientes) {
            if(cliente.getCpf().equals(cpfDigitado)) {
               return cliente;
           }
        }
        return null;
    }
}
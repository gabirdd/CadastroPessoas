// Classe responsável por representar uma Pessoa no sistema.
// Contém os dados pessoais e métodos para cadastro e exibição.
public class Pessoa  {
    private String nome;
    private int idade;
    private String cpf;
    private String telefone;
    private String email;

    public String getCpf() {
        return cpf;
    }

    public Pessoa (String nome, int idade, String cpf, String telefone, String email){
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
    }

    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("CPF: " + cpf);
        System.out.println("Telefone: " + telefone);
        System.out.println("Email: " + email);

    }
}
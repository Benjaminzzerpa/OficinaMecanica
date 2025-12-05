package controle;

import modelo.Cliente;
import modelo.Veiculo;
import java.util.Scanner;

public class Principal {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE OFICINA MECÂNICA ===");
        
        Cliente cliente1 = cadastrarCliente();
        
        Veiculo veiculo1 = cadastrarVeiculo(cliente1);
        
        System.out.println("\n=== DADOS CADASTRADOS ===");
        System.out.println(cliente1);
        System.out.println(veiculo1);
        
        System.out.println("\nProjeto finalizado com sucesso! Pronto para entrega.");
        sc.close();
    }

    public static Cliente cadastrarCliente() {
        System.out.println("\n--- Cadastro de Cliente ---");
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();
        System.out.print("E-mail: ");
        String email = sc.nextLine();

        return new Cliente(cpf, nome, endereco, telefone, email);
    }

    public static Veiculo cadastrarVeiculo(Cliente dono) {
        System.out.println("\n--- Cadastro de Veículo ---");
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        System.out.print("Modelo: ");
        String modelo = sc.next();
        System.out.print("Ano: ");
        int ano = sc.nextInt();
        sc.nextLine(); // limpar buffer
        System.out.print("Fabricante: ");
        String fabricante = sc.nextLine();
        System.out.print("Cor: ");
        String cor = sc.nextLine();

        return new Veiculo(placa, modelo, ano, fabricante, cor, dono);
    }
}
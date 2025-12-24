package App;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Model.Funcionario;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List <Funcionario> funcionario = new ArrayList<>();
 
        System.out.println("Digite a quantidade de funcionarios:");
        int qtdFuncionario =  sc.nextInt();

        for (int i = 0; i < qtdFuncionario; i++) {
            sc.nextLine();
            System.out.println("Digite o id do funcionario " + (i + 1));
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Digite o nome do funcionario " + (i + 1));
            String nome = sc.nextLine();
            System.out.println("Digite o salario do funcionario " + (i + 1));
            double salario = sc.nextDouble();
            Funcionario f = new Funcionario(id, nome, salario);
            funcionario.add(f);
        }

        System.out.println("Digite o id do funcionário que aumentará o salário: ");
        int id = sc.nextInt();

        for (Funcionario funcionario2 : funcionario) {
            if (id == funcionario2.getId()) {
                System.out.println("Digite a porcentagem:");
                double porcentagem = sc.nextDouble();
                funcionario2.porcentagemSalario(porcentagem);
                
            }
        }

        
        System.out.println(funcionario);

        sc.close();
    }
    
}

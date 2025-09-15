package salario;

import java.util.Scanner;


public class NovoSalario {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		float salario, abono;
		
		System.out.println("Digite o salário: ");
		salario = leia.nextFloat();
		
		System.out.println("Digite o abono: ");
		abono = leia.nextFloat();
		
		float novoSalario = salario + abono;
		
		System.out.println(novoSalario);
		
	}

}

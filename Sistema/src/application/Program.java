package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entitities.Contract;
import entitities.Installment;
import services.ContractService;
import services.PaypalService;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Entre com dados do Contrato:");
		System.out.print("Numero: ");
		int number = sc.nextInt();
		System.out.print("Data dia/mes/ano: ");
		LocalDate date = LocalDate.parse(sc.next(),fmt);
		System.out.print("Valor do Contrato: ");
		double totalvalue = sc.nextDouble();
		
		Contract contract = new Contract(number, date, totalvalue);
		
		System.out.print("entre com numero de parcelas: ");
		int n = sc.nextInt();
		
		ContractService contractService = new ContractService(new PaypalService());
		
		contractService.processContract(contract, n);
		System.out.println("Parcelas: ");
		
		for (Installment installment: contract.getInstallments()) {
			System.out.println(installment.toString());
		}
		sc.close();
	}
}

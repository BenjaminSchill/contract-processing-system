package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.entities.Installment;
import model.exceptions.BusinessException;
import model.services.ContractService;
import model.services.PaypalService;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		try { 
			System.out.println("Enter the contract details: ");
			System.out.print("Number: ");
			int number = sc.nextInt(); 
			sc.nextLine(); 
			System.out.print("Date (DD/MM/YYYY): ");
			LocalDate date = LocalDate.parse(sc.nextLine(), DATE_FORMATTER); 
			System.out.print("Contract value: ");
			double contractValue = sc.nextDouble();
			sc.nextLine(); 
			System.out.print("Enter the number of installments: ");
			int installmentsNumber = sc.nextInt();
			sc.nextLine(); 
			
			Contract contract = new Contract(number, date, contractValue);
			
			ContractService contractService = new ContractService(new PaypalService());
			contractService.processContract(contract, installmentsNumber);
			
			System.out.println("Installments:");
			
			for (Installment inst : contract.getInstallments()) {
				System.out.println(inst);
			}
		}
		catch (InputMismatchException | DateTimeParseException e) {
		    System.out.println("Processing error: Please check if numbers or dates were entered correctly.");
		}
		catch (BusinessException e) { 
			System.out.println(e.getMessage());
		}
			
		sc.close();
	}
	public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
}

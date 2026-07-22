package model.services;

import java.time.LocalDate;

import model.entities.Contract;
import model.entities.Installment;
import model.exceptions.BusinessException;

public class ContractService {
	
	private OnlinePaymentService paymentService; 
	
	public ContractService(OnlinePaymentService paymentService) {
		this.paymentService = paymentService;
	}

	public void processContract(Contract contract, int months) { 
		
	    	if (contract.getTotalValue() <= 0) { 
	    		throw new BusinessException("Contract value must be greater than zero.");
	    	}
	    	if (months <= 0) { 
	    		throw new BusinessException("Total of months must be greater than zero.");
	    	}
	    	
		double baseValue = contract.getTotalValue() / months;
		 
		for (int i = 1; i <= months; i++ ) { 
			LocalDate dueDate = contract.getDate().plusMonths(i);
			 
			double interest = paymentService.interest(baseValue, i);
			double basePlusInterest = baseValue + interest; 
			double paymentFee = paymentService.paymentFee(basePlusInterest); 
			double total = basePlusInterest + paymentFee;
			 
			contract.addInstallment(new Installment(dueDate, total));
		}
	}
}

package com.Ramach1996.ExpenseTracker.Services;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ramach1996.ExpenseTracker.POJOs.ExpensePaymentStatus;
import com.Ramach1996.ExpenseTracker.POJOs.Expenses;
import com.Ramach1996.ExpenseTracker.Repositories.ExpensePaymentStatusRepository;

@Service
public class ExpensePaymentStatusServices {
	@Autowired
	private ExpensePaymentStatusRepository expensePaymentStatusRepository;// = new ExpensesRepository();
//	@Autowired
//	private CommanServices commanServices;

	//{ 1-paid, 2-unpaid, 3-FutureExpense, 4-Deleted} ==> 4 means, Rent 11K Deleted after Last Modified time
	public boolean setPaymentStatus(Expenses expense, String paymentStatus) {
		try {
			boolean paymentExists = expensePaymentStatusRepository.existsById(expense.getExpense_id());
			ExpensePaymentStatus payment;
			if(paymentExists) {
				payment = expensePaymentStatusRepository.findById(expense.getExpense_id()).get();
			}else {
				payment = new ExpensePaymentStatus();				
			}
			int status = paymentStatus.equals("paid")?1:
				(paymentStatus.equals("unpaid")?2:
					paymentStatus.equals("future_expense")?3:4);
			payment.setExpense(expense);
			payment.setStatus(status);
			payment.setStatusTime(LocalDate.now());
			expensePaymentStatusRepository.save(payment);
			return true;
		} catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public void persistStatus(long e_id, String status) {
		
	}
}

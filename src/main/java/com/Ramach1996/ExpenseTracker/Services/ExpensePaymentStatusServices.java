package com.Ramach1996.ExpenseTracker.Services;

import java.time.Year;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ramach1996.ExpenseTracker.POJOs.ExpensePaymentStatus;
import com.Ramach1996.ExpenseTracker.POJOs.ReturnParams;
import com.Ramach1996.ExpenseTracker.Repositories.ExpensePaymentStatusRepository;

@Service
public class ExpensePaymentStatusServices {
	@Autowired
	private ExpensePaymentStatusRepository expensePaymentStatusRepository;// = new ExpensesRepository();

	public boolean persistExpenses(String[] values) {
//		String month = values[0];
//		String title = values[1];
//		String category = values[2];
//		String amount = values[3];
//		String type = values[4];
//		int type_id = expensePaymentStatusRepository.getTypeId(type);
////		int pe_id = plannedExpenseServices.getPEId(title,category,amount);
////		expensesRepository.save();
		return false;
	}

}

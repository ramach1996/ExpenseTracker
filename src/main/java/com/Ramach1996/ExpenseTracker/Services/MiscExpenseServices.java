package com.Ramach1996.ExpenseTracker.Services;

import java.time.Year;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ramach1996.ExpenseTracker.POJOs.Expenses;
import com.Ramach1996.ExpenseTracker.POJOs.MiscExpenses;
import com.Ramach1996.ExpenseTracker.POJOs.ReturnParams;
import com.Ramach1996.ExpenseTracker.Repositories.ExpensesRepository;
import com.Ramach1996.ExpenseTracker.Repositories.MiscExpensesRepository;
import com.Ramach1996.ExpenseTracker.Repositories.PlannedExpensesRepository;

@Service
public class MiscExpenseServices {
	@Autowired
	private MiscExpensesRepository miscExpensesRepository;// = new ExpensesRepository();

	public static void persistMiscExpenses(Expenses MiscParentId, String title, String amount) {
		// TODO Auto-generated method stub
		MiscExpenses miscExpense = new MiscExpenses();
	}

}

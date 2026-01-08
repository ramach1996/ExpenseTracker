package com.Ramach1996.ExpenseTracker.Services;

import java.time.Year;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ramach1996.ExpenseTracker.POJOs.ExpenseTypes;
import com.Ramach1996.ExpenseTracker.POJOs.Expenses;
import com.Ramach1996.ExpenseTracker.POJOs.PlannedExpenses;
import com.Ramach1996.ExpenseTracker.POJOs.ReturnParams;
import com.Ramach1996.ExpenseTracker.Repositories.ExpensesRepository;

@Service
public class ExpenseServices {
	@Autowired
	private ExpensesRepository expensesRepository;// = new ExpensesRepository();
	@Autowired
	private PlannedExpenseServices plannedExpenseServices;
	@Autowired
	private ExpenseTypesServices expenseTypesServices;

	public boolean getCurrentMonth(String date) {
		LocalDate currentDate = LocalDate.now();
		int currentMonth = currentDate.getMonthValue();
		int currentYear = currentDate.getYear();
		String[] values = date.split("-");
		int month = Integer.parseInt(values[0]);
		int year = Integer.parseInt(values[1]);
		if(year==currentYear && month==currentMonth)
			return true;
		return false;
	}

	public ReturnParams getExpensesCountForMonth(String value) {
		String[] values = value.split("-");
		Year year = Year.parse(values[0]);
		Month month = Month.of(Integer.parseInt(values[1]));
		List<Expenses> expense_values = expensesRepository.findExpensesForMonth(year,month);
		ReturnParams RP = new ReturnParams();
		RP.setIntVal(expense_values.size());
		System.out.println("Count: " + RP.getIntVal());
		for(Expenses val : expense_values) {
			System.out.println(val.getAmount());
		}
		return RP;
	}

	public List<Expenses> getExpensesForMonth(String value) {
		String[] values = value.split("-");
		Year year = Year.parse(values[0]);
		Month month = Month.of(Integer.parseInt(values[1]));
		List<Expenses> expense_values = expensesRepository.findExpensesForMonth(year,month);
		System.out.println(expense_values.size());
		for(Expenses val : expense_values) {
			System.out.println(val.getAmount());
		}
		return expense_values;
	}

	public boolean persistExpenses(String[] values) {
		String month = values[0];
		String title = values[1];
		String category = values[2];
		String amount = values[3];
		String type = values[4];
		String due_date = values[5];
		ExpenseTypes expenseType = expenseTypesServices.getTypeId(type);
		PlannedExpenses plannedExpenses = null;
		if(type.equals("Planned")) {
			plannedExpenses = plannedExpenseServices.getPEId(title,category,amount,due_date);
			persistExpenses(month, title, category, amount, expenseType, plannedExpenses);
		}
		else if(type.equals("Miscellaneous")) {
			long ExpensesParentId = expensesRepository.findByName(type);
			Expenses ExpensesParent;
			if(ExpensesParentId==0) {
				ExpensesParent = persistExpenses(month, type, "Misc", "0", expenseType, null);
			} else
				ExpensesParent = expensesRepository.findById(ExpensesParentId).get();
			MiscExpenseServices.persistMiscExpenses(ExpensesParent, title,amount);
			Double total_amount = ExpensesParent.getAmount();
			ExpensesParent.setAmount(total_amount+(Double.parseDouble(amount)));
			expensesRepository.save(ExpensesParent);
		}else {
			persistExpenses(month, title, category, amount, expenseType, plannedExpenses);
		}
		return true;
	}
	
	private Expenses persistExpenses(String month, String title, String category, String amount, ExpenseTypes expenseType, PlannedExpenses plannedExpenses) {
		String[] month_value = month.split("-");
		Year expense_year = Year.of(Integer.parseInt(month_value[0]));
		Month expense_month = Month.of(Integer.parseInt(month_value[1]));
		Expenses expense = new Expenses();
		expense.setTitle(title);
		expense.setCategory(category);
		expense.setAmount(Double.parseDouble(amount));
		expense.setExpense_month(expense_month);
		expense.setExpense_year(expense_year);
		expense.setExpenseDate(LocalDate.now());
		expense.setExpenseType(expenseType);
		expense.setPlannedExpense(plannedExpenses);
		expensesRepository.save(expense);
		return expense;
	}

}

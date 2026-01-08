package com.Ramach1996.ExpenseTracker.Services;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ramach1996.ExpenseTracker.POJOs.PlannedExpenses;
import com.Ramach1996.ExpenseTracker.Repositories.PlannedExpensesRepository;

@Service
public class PlannedExpenseServices {
	@Autowired
	private PlannedExpensesRepository plannedexpensesRepository;// = new ExpensesRepository();

	public PlannedExpenses getPEId(String name, String category, String amount, String due_date) {
		long id = plannedexpensesRepository.findPlannedExpensesId(name,category);
		if(id == 0) {
			PlannedExpenses pe = new PlannedExpenses();
			pe.setExpense_name(name);
			pe.setExpense_amount(Double.parseDouble(amount));
			pe.setLast_date(Integer.parseInt(due_date));
			pe.setCreatedDate(LocalDate.now());
			plannedexpensesRepository.save(pe);
			id = pe.getPE_id();
		}
		System.out.println("PE Val: "+id);
		return plannedexpensesRepository.findById(id).get();
	}

}

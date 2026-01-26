package com.Ramach1996.ExpenseTracker.Services;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.Year;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ramach1996.ExpenseTracker.POJOs.Expenses;
import com.Ramach1996.ExpenseTracker.POJOs.PlannedExpenses;
import com.Ramach1996.ExpenseTracker.Repositories.PlannedExpensesRepository;

@Service
public class PlannedExpenseServices {
	@Autowired
	private PlannedExpensesRepository plannedexpensesRepository;// = new ExpensesRepository();
	@Autowired
	private CommanServices commanServices;

	public PlannedExpenses persistPlannedExpenses(String name, String category, String amount, String due_date) {
		long id = plannedexpensesRepository.findPlannedExpensesId(name,category);
		if(id == 0) {
			PlannedExpenses pe = new PlannedExpenses();
			pe.setExpense_name(name);
			pe.setExpense_category(category);
			pe.setExpense_amount(Double.parseDouble(amount));
			pe.setLast_date(Integer.parseInt(due_date));
//			pe.setFrequency(ExpenseFrequency.valueOf(frequency));
			pe.setCreatedDate(LocalDateTime.now());
			plannedexpensesRepository.save(pe);
			id = pe.getPE_id();
		}
		commanServices.print("PE Val: "+id);
		return plannedexpensesRepository.findById(id).get();
	}

	public List<PlannedExpenses> findExpensesForMonth(Year year, Month month, HashSet<Long> PE_IDs) {
		String date = year.toString() +"-"+ month.getValue() +"-31";
		commanServices.print(date);
		List<PlannedExpenses> PEs ;
		if(PE_IDs.size()>0)
			PEs = plannedexpensesRepository.findExpensesByIDs(PE_IDs, date);
		else
			PEs = plannedexpensesRepository.findExpensesByDate(date);
		commanServices.print(PEs.size());
		return PEs;
	}

	public PlannedExpenses getPlannedExpenses(long pe_id) {
//		long id = Long.parseLong(pe_id);
		return plannedexpensesRepository.findById(pe_id).get();
	}
}

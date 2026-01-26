package com.Ramach1996.ExpenseTracker.Services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ramach1996.ExpenseTracker.POJOs.Expenses;
import com.Ramach1996.ExpenseTracker.POJOs.MiscExpenses;
import com.Ramach1996.ExpenseTracker.Repositories.MiscExpensesRepository;

@Service
public class MiscExpenseServices {
	@Autowired
	private MiscExpensesRepository miscExpensesRepository;// = new ExpensesRepository();

	public boolean persistMiscExpenses(Expenses MiscParentId, String title, String amount) {
		// TODO Auto-generated method stub
		try {
			MiscExpenses miscExpense = new MiscExpenses();
			miscExpense.setExpense(MiscParentId);
			miscExpense.setMisc_name(title);
			miscExpense.setAmount(Double.parseDouble(amount));
			miscExpense.setCreatedDate(LocalDate.now());
			miscExpensesRepository.save(miscExpense);
			return true;
		} catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public List<MiscExpenses> getMisc_Expenses(long expense_id) {
		return miscExpensesRepository.findByExpenseId(expense_id);
	}

}

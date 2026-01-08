package com.Ramach1996.ExpenseTracker.Services;

import java.time.LocalDate;
import org.springframework.stereotype.Service;
@Service
public class HomeRequestServices {
//	@Autowired
//	private ExpensesRepository expensesRepository;// = new ExpensesRepository();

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
}

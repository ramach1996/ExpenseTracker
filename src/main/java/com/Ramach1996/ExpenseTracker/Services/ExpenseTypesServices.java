package com.Ramach1996.ExpenseTracker.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Ramach1996.ExpenseTracker.POJOs.ExpenseTypes;
import com.Ramach1996.ExpenseTracker.Repositories.ExpenseTypesRepository;

@Service
public class ExpenseTypesServices {
	@Autowired
	private ExpenseTypesRepository expenseTypesRepository;// = new ExpensesRepository();
	@Autowired
	private CommanServices commanServices;

	public ExpenseTypes getTypeId(String name) {
		long id = expenseTypesRepository.findIdByName(name);
		if(id==0) {
			ExpenseTypes et = new ExpenseTypes();
			et.setTypeName(name);
			expenseTypesRepository.save(et);
			id = et.getET_id();
		}
		commanServices.print("ET Val: "+id);
		return expenseTypesRepository.findById(id).get();
	}

}

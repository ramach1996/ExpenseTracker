package com.Ramach1996.ExpenseTracker.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.Ramach1996.ExpenseTracker.POJOs.Expenses;
import com.Ramach1996.ExpenseTracker.POJOs.ReturnParams;
import com.Ramach1996.ExpenseTracker.Services.ExpenseServices;

@RestController
public class ExpenseRequestMappings {
	@Autowired
	private ExpenseServices ExpenseServices;

	@RequestMapping(value="/getExpensesCount", method=RequestMethod.GET)
	@ResponseBody
	public ReturnParams getExpensesCount(String values) {
		System.out.println(values);
		return ExpenseServices.getExpensesCountForMonth(values);
	}
	
	@RequestMapping(value="/getExpenses", method=RequestMethod.GET)
	@ResponseBody
	public List<Expenses> getExpenses(String values) {
		System.out.println(values);
		return ExpenseServices.getExpensesForMonth(values);
	}
	@RequestMapping(value="/persistExpenses", method=RequestMethod.GET)
//	@PostMapping(value="/persistExpenses", consumes="text/plain")
	public boolean persistExpenses(String[] values) {
		System.out.println("1: "+values.length);
		return ExpenseServices.persistExpenses(values);
//		return false;
	}
//	@PostMapping(value="/persistExpenses")
//	public boolean persistExpenses() {
//		System.out.println("2: ");
////		return ExpenseServices.persistExpenses(values);
//		return false;
//	}
}


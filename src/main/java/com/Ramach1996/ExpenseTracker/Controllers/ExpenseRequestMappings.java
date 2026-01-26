package com.Ramach1996.ExpenseTracker.Controllers;

import java.util.ArrayList;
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
import com.Ramach1996.ExpenseTracker.POJOs.ReturnExpenseParams;
import com.Ramach1996.ExpenseTracker.POJOs.ReturnParams;
import com.Ramach1996.ExpenseTracker.Services.CommanServices;
import com.Ramach1996.ExpenseTracker.Services.ExpenseServices;

@RestController
public class ExpenseRequestMappings {
	@Autowired
	private ExpenseServices ExpenseServices;
	@Autowired
	private CommanServices commanServices;

	@RequestMapping(value="/getExpensesCount", method=RequestMethod.GET)
	@ResponseBody
	public ReturnParams getExpensesCount(String values) {
		commanServices.print(values);
		return ExpenseServices.getExpensesCountForMonth(values);
	}
	
	@PostMapping("/changePaymentStatus")
	public ReturnParams ChangePaymentStatus(@RequestBody String[] values) {
		commanServices.print(values + " - ");
		return ExpenseServices.ChangePaymentStatus(values);
	}

	@RequestMapping(value="/getExpenses", method=RequestMethod.GET)
	@ResponseBody
	public ArrayList<ArrayList<ReturnExpenseParams>> getExpenses(String[] values) {
		commanServices.print(values);
		return ExpenseServices.getExpensesForMonth(values);
	}
	@RequestMapping(value="/persistExpenses", method=RequestMethod.GET)
	public boolean persistExpenses(String[] values) {
		commanServices.print(values);
		return ExpenseServices.persistExpenses(values);
	}
}


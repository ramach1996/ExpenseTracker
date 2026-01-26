package com.Ramach1996.ExpenseTracker.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.Ramach1996.ExpenseTracker.Services.HomeRequestServices;

@Controller
public class PagesMappings {
	@Autowired
	private HomeRequestServices homeRequestServices;
	
	@RequestMapping(value="/home", method=RequestMethod.GET)
	public String getHomePage() {
		return "home";
	}

	@RequestMapping(value="/", method=RequestMethod.GET)
	public String ram() {
		return "expenses.html";
	}

	@RequestMapping(value="/current-month", method=RequestMethod.GET)
	public boolean currentMonth(String date) {
		return homeRequestServices.getCurrentMonth(date);
	}
}

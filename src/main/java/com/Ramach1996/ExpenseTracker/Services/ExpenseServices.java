package com.Ramach1996.ExpenseTracker.Services;

import java.time.Year;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ramach1996.ExpenseTracker.POJOs.ExpenseTypes;
import com.Ramach1996.ExpenseTracker.POJOs.Expenses;
import com.Ramach1996.ExpenseTracker.POJOs.MiscExpenses;
import com.Ramach1996.ExpenseTracker.POJOs.PlannedExpenses;
import com.Ramach1996.ExpenseTracker.POJOs.ReturnExpenseParams;
import com.Ramach1996.ExpenseTracker.POJOs.ReturnParams;
import com.Ramach1996.ExpenseTracker.Repositories.ExpensesRepository;

@Service
public class ExpenseServices {
	@Autowired
	private ExpensesRepository expensesRepository;// = new ExpensesRepository();
	@Autowired
	private CommanServices commanServices;
	@Autowired
	private PlannedExpenseServices plannedExpenseServices;
	@Autowired
	private ExpenseTypesServices expenseTypesServices;
	@Autowired
	private ExpensePaymentStatusServices paymentStatus;
	@Autowired
	private MiscExpenseServices miscExpenseServices;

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
		commanServices.print("Count: " + RP.getIntVal());
		for(Expenses val : expense_values) {
			commanServices.print(val.getAmount());
		}
		return RP;
	}

	public ArrayList<ArrayList<ReturnExpenseParams>> getExpensesForMonth(String[] value) {
		String[] values = value[0].split("-");
		Year year = Year.parse(values[0]);
		Month month = Month.of(Integer.parseInt(values[1]));
		int ProMode = value[1].equals("enabled")?0:1;
		List<Expenses> expense_values = expensesRepository.findExpensesForMonth(year,month);
		commanServices.print(expense_values.size());

		HashSet<Long> PE_IDs = new HashSet<Long>();

		ArrayList<ArrayList<ReturnExpenseParams>> REPs = new ArrayList<ArrayList<ReturnExpenseParams>>();

		ArrayList<ReturnExpenseParams> Paid_PEs = new ArrayList<ReturnExpenseParams>();
		ArrayList<ReturnExpenseParams> UPEs = new ArrayList<ReturnExpenseParams>();
		ArrayList<ReturnExpenseParams> MEs = new ArrayList<ReturnExpenseParams>();
		for(Expenses expense : expense_values) {
			commanServices.print(expense.getAmount());
			String expenseType = expense.getExpenseType().getTypeName();
			if(expenseType.equalsIgnoreCase("Unplanned"))
				UPEs.add(SetReturnParam(expense,ProMode));
			if(expenseType.equalsIgnoreCase("Planned")) {
				int paymentStatus = expense.getExpensePaymentStatus().getStatus();
				if(paymentStatus == 1)
					Paid_PEs.add(SetReturnParam(expense,ProMode)); 
				else if(paymentStatus==2 || paymentStatus == 3)
					Paid_PEs.add(SetReturnParam(expense,ProMode,"unpaid"));
				PE_IDs.add(expense.getPlannedExpense().getPE_id());
			}
			if(expenseType.equalsIgnoreCase("Miscellaneous")) {
				UPEs.add(SetReturnParam(expense,ProMode));
				long expense_id = expense.getExpense_id();
				List<MiscExpenses> misc_expenses = miscExpenseServices.getMisc_Expenses(expense_id);
				for(MiscExpenses misc : misc_expenses) {
					MEs.add(SetReturnParam(misc,"paid"));
				}
			}
		}
		List<PlannedExpenses> planned_expense_values = plannedExpenseServices.findExpensesForMonth(year,month,PE_IDs);
		ArrayList<ReturnExpenseParams> Unpaid_PEs = new ArrayList<ReturnExpenseParams>();
		planned_expense_values.forEach(pe -> {
			Unpaid_PEs.add(SetReturnParam(pe, "unpaid"));
		});
		REPs.add(Unpaid_PEs);
		REPs.add(UPEs);
		REPs.add(Paid_PEs);
		REPs.add(MEs);
		return REPs;
	}

	private ReturnExpenseParams SetReturnParam(MiscExpenses misc, String paymentStatus) {
		ReturnExpenseParams REPs = new ReturnExpenseParams();
		REPs.setE_id(misc.getMisc_id());
		REPs.setName(misc.getMisc_name());
		REPs.setAmount(misc.getAmount());
		REPs.setPaymentStatus(paymentStatus);
		return REPs;
	}

	private ReturnExpenseParams SetReturnParam(Expenses expense,int ProMode) {
		return SetReturnParam(expense,ProMode,"paid");
	}
	
	private ReturnExpenseParams SetReturnParam(Expenses expense,int ProMode, String paymentStatus) {
		ReturnExpenseParams REPs = new ReturnExpenseParams();
		if(ProMode == 0 || paymentStatus == "unpaid") {
			REPs.setE_id(expense.getExpense_id());
			if(expense.getPlannedExpense() != null)
				REPs.setPe_id(expense.getPlannedExpense().getPE_id());
		}
		REPs.setName(expense.getTitle());
		REPs.setCategory(expense.getCategory());
		REPs.setType(expense.getExpenseType().getTypeName());
		REPs.setAmount(expense.getAmount());
		REPs.setPaymentStatus(paymentStatus);
		return REPs;
	}
	
	private ReturnExpenseParams SetReturnParam(PlannedExpenses expense, String paymentStatus) {
		ReturnExpenseParams REPs = new ReturnExpenseParams();
		REPs.setPe_id(expense.getPE_id());
		REPs.setName(expense.getExpense_name());
		REPs.setCategory(expense.getExpense_category());
		REPs.setType("planned");
		REPs.setAmount(expense.getExpense_amount());
		REPs.setPaymentStatus(paymentStatus);
		return REPs;
	}

	public boolean persistExpenses(String[] values) {
		String month = values[0];
		String title = values[1];
		String category = values[2];
		String amount = values[3];
		String type = values[4];
		String due_date = values[5];
		commanServices.print("Type: " + type);
		return persistExpenses(month, title,category,amount,type,due_date);
	}
	public boolean persistExpenses(String month, String title, String category, String amount, String type, String due_date) {
		ExpenseTypes expenseType = expenseTypesServices.getTypeId(type);
		PlannedExpenses plannedExpenses = null;
		if(type.equalsIgnoreCase("Planned")) {
			plannedExpenses = plannedExpenseServices.persistPlannedExpenses(title,category,amount, due_date);
//			Expenses expense = persistExpenses(month, title, category, amount, expenseType, plannedExpenses);
//			paymentStatus.setPaymentStatus(expense, "unpaid");
		}
		else if(type.equalsIgnoreCase("Miscellaneous")) {
			long ExpensesParentId = expensesRepository.findByName(type);
			commanServices.print("Id: " + ExpensesParentId);
			Expenses ExpensesParent;
			if(ExpensesParentId==0) {
				ExpensesParent = persistExpenses(month, type, type, 0, expenseType, null);
			} else {
				commanServices.print("Amount: ");
				ExpensesParent = expensesRepository.findById(ExpensesParentId).get();
				commanServices.print("Amount: " + ExpensesParent.getAmount());
			}
			boolean isPersisted = miscExpenseServices.persistMiscExpenses(ExpensesParent, title, amount);
			if(isPersisted) {
				Double total_amount = ExpensesParent.getAmount();
				ExpensesParent.setAmount(total_amount+(Double.parseDouble(amount)));
				expensesRepository.save(ExpensesParent);
			}
		}else {
			persistExpenses(month, title, category, Double.parseDouble(amount), expenseType, plannedExpenses);
		}
		return true;
	}
	
	private Expenses persistExpenses(String month, String title, String category, double amount, ExpenseTypes expenseType, PlannedExpenses plannedExpenses) {
		commanServices.print("Month: " + month);
		String[] month_value = month.split("-");
		Year expense_year = Year.of(Integer.parseInt(month_value[0]));
		commanServices.print("Month Val: " + month_value[1]);
		int expense_month = Integer.parseInt(month_value[1]);
		commanServices.print("Month: " + expense_month);
		Expenses expense = new Expenses();
		expense.setTitle(title);
		expense.setCategory(category);
		expense.setAmount(amount);
		expense.setExpense_month(expense_month);
		expense.setExpense_year(expense_year);
		expense.setExpenseDate(LocalDateTime.now());
		expense.setExpenseType(expenseType);
		expense.setPlannedExpense(plannedExpenses);
		expensesRepository.save(expense);
		return expense;
	}

	public ReturnParams ChangePaymentStatus(String[] values) {
		long pe_id = Long.parseLong(values[0]);
		long e_id = Long.parseLong(values[1]);
		String status = values[2];
		commanServices.print("pe_id: "+pe_id + " - e_id: " + e_id + " - status: " + status);
		Expenses expense;
		if(e_id == 0) {
			PlannedExpenses plannedExpenses = plannedExpenseServices.getPlannedExpenses(pe_id);
			expense = persistExpenses(plannedExpenses);
			
		} else
			expense = expensesRepository.findById(e_id).get();
		paymentStatus.setPaymentStatus(expense,status);
//		expense
		ReturnParams RP = new ReturnParams();
		RP.setStringVal("Success");
		return RP;
	}

	private Expenses persistExpenses(PlannedExpenses plannedExpenses) {
		String Month = LocalDateTime.now().getYear() + "-" + LocalDateTime.now().getMonthValue();
		ExpenseTypes expenseType = expenseTypesServices.getTypeId("planned");
		return persistExpenses(Month, plannedExpenses.getExpense_name(), plannedExpenses.getExpense_category(),plannedExpenses.getExpense_amount(), expenseType, plannedExpenses);
	}

}

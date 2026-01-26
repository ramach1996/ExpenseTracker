package com.Ramach1996.ExpenseTracker.Repositories;

import java.time.Month;
import java.time.Year;
import java.util.HashSet;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.Ramach1996.ExpenseTracker.POJOs.PlannedExpenses;

@Repository
public interface PlannedExpensesRepository extends CrudRepository<PlannedExpenses,Long>{

//	abstract
//	@Query("SELECT * FROM expenses e WHERE expense_month")
//    List<Expenses> getExpnese(@Param("month") Month month,@Param("year") Year year);

	@Query(value="SELECT coalesce((SELECT pe_id FROM planned_expenses pe WHERE pe.expense_name = :expense_name and pe.expense_category = :category),0)",nativeQuery=true)
	public long findPlannedExpensesId(String expense_name, String category);

	@Query(value="select * from planned_expenses pe where pe.created_date < DATE_FORMAT(:date, '%Y-%m-31') and pe.pe_id not in (:pe_ids)",nativeQuery=true)
	public List<PlannedExpenses> findExpensesByIDs(HashSet<Long> pe_ids, String date);

	@Query(value="select * from planned_expenses pe where pe.created_date < DATE_FORMAT(:date, '%Y-%m-31')",nativeQuery=true)
	public List<PlannedExpenses> findExpensesByDate(String date);
}

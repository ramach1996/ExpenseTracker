package com.Ramach1996.ExpenseTracker.Repositories;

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
}

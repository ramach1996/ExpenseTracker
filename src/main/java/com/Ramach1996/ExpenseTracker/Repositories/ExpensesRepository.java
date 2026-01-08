package com.Ramach1996.ExpenseTracker.Repositories;

import java.time.Month;
import java.time.Year;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.Ramach1996.ExpenseTracker.POJOs.Expenses;

@Repository
public interface ExpensesRepository extends CrudRepository<Expenses,Long>{

//	abstract
//	@Query("SELECT * FROM expenses e WHERE expense_month")
//    List<Expenses> getExpnese(@Param("month") Month month,@Param("year") Year year);

	@Query(value="SELECT * FROM expenses e WHERE e.expense_month = :expense_month and e.expense_year= :expense_year",nativeQuery=true)
	public List<Expenses> findExpensesForMonth(Year expense_year, Month expense_month);

	@Query(value="SELECT coalesce((SELECT e.expense_id FROM expenses e WHERE e.title = :type),0)",nativeQuery=true)
	public long findByName(String type);
}

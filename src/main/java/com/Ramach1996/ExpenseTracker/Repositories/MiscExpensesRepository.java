package com.Ramach1996.ExpenseTracker.Repositories;

import java.time.Month;
import java.time.Year;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.Ramach1996.ExpenseTracker.POJOs.MiscExpenses;

@Repository
public interface MiscExpensesRepository extends CrudRepository<MiscExpenses,Long>{

//	abstract
//	@Query("SELECT * FROM expenses e WHERE expense_month")
//    List<Expenses> getExpnese(@Param("month") Month month,@Param("year") Year year);

//	@Query(value="SELECT * FROM misc_expenses e ",nativeQuery=true)
//	public List<MiscExpenses> findExpensesForMonth();
}

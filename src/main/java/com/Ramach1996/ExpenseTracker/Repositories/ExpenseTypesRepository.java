package com.Ramach1996.ExpenseTracker.Repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.Ramach1996.ExpenseTracker.POJOs.ExpenseTypes;

@Repository
public interface ExpenseTypesRepository extends CrudRepository<ExpenseTypes,Long>{

//	abstract
//	@Query("SELECT * FROM expenses e WHERE expense_month")
//    List<Expenses> getExpnese(@Param("month") Month month,@Param("year") Year year);

//	@Query(value="SELECT * FROM expenses e WHERE e.expense_month = :expense_month and e.expense_year= :expense_year",nativeQuery=true)
//	public List<Expenses> findExpensesForMonth(Year expense_year, Month expense_month);
//
	@Query(value="SELECT Coalesce((SELECT e.et_id FROM expense_types e WHERE e.type_name = :name),0)",nativeQuery=true)
	public long findIdByName(String name);
}

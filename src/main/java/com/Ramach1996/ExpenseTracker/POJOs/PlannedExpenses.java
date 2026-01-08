package com.Ramach1996.ExpenseTracker.POJOs;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "planned_expenses" /*,
    indexes = {
//        @Index(name = "idx_planned_status", columnList = "paid_status")
    }*/
)
public class PlannedExpenses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long PE_id;   // PK & FK

    private String expense_name;
    private String expense_category;
    private double expense_amount;
    @Column(name = "due_date")
    private int Last_date;

    @Column(name = "created_date")
    private LocalDate createdDate;

    @OneToOne(mappedBy = "plannedExpense", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Expenses expense;

	public long getPE_id() {
		return PE_id;
	}

	public void setPE_id(long pE_id) {
		PE_id = pE_id;
	}

	public String getExpense_name() {
		return expense_name;
	}

	public void setExpense_name(String expense_name) {
		this.expense_name = expense_name;
	}

	public double getExpense_amount() {
		return expense_amount;
	}

	public void setExpense_amount(double expense_amount) {
		this.expense_amount = expense_amount;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}

	public Expenses getExpense() {
		return expense;
	}

	public void setExpense(Expenses expense) {
		this.expense = expense;
	}

	public String getExpense_category() {
		return expense_category;
	}

	public void setExpense_category(String expense_category) {
		this.expense_category = expense_category;
	}

	public int getLast_date() {
		return Last_date;
	}

	public void setLast_date(int last_date) {
		Last_date = last_date;
	}

    
}

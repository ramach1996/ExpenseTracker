package com.Ramach1996.ExpenseTracker.POJOs;

import java.time.LocalDate;
import java.time.Month;
import java.time.Year;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Index;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "expenses",
    indexes = {
        @Index(name = "idx_expense_YearMonth", columnList = "expenseYear,expenseMonth")
    }
)
public class Expenses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long expense_id;   // PK

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private Double amount;

    @Column(name = "expense_year", nullable = false)
    private Year expense_year;

    @Column(name = "expense_month", nullable = false)
    private Month expense_month;
    
    @Column(name = "expense_date", nullable = false)
    private LocalDate expenseDate;

    /* ================= FK ================= */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "ET_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_expense_type")
    )
    private ExpenseTypes expenseType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "PE_id",
        nullable = true,
         foreignKey = @ForeignKey(name = "fk_planned_expenses")
    )
    private PlannedExpenses plannedExpense;
    /* ================= CHILD RELATIONS ================= */

    @OneToOne(mappedBy = "expense", cascade = CascadeType.ALL)
    private MiscExpenses miscExpense;

    @OneToOne(mappedBy = "expense", cascade = CascadeType.ALL)
    private ExpensePaymentStatus expensePaymentStatus;

    public Long getExpense_id() {
		return expense_id;
	}

	public void setExpense_id(Long expense_id) {
		this.expense_id = expense_id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Year getExpense_year() {
		return expense_year;
	}

	public void setExpense_year(Year expense_year) {
		this.expense_year = expense_year;
	}

	public Month getExpense_month() {
		return expense_month;
	}

	public void setExpense_month(Month expense_month) {
		this.expense_month = expense_month;
	}

	public LocalDate getExpenseDate() {
		return expenseDate;
	}

	public void setExpenseDate(LocalDate expenseDate) {
		this.expenseDate = expenseDate;
	}

	public ExpenseTypes getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(ExpenseTypes expenseType) {
		this.expenseType = expenseType;
	}

	public PlannedExpenses getPlannedExpense() {
		return plannedExpense;
	}

	public void setPlannedExpense(PlannedExpenses plannedExpense) {
		this.plannedExpense = plannedExpense;
	}

	public MiscExpenses getMiscExpense() {
		return miscExpense;
	}

	public void setMiscExpense(MiscExpenses miscExpense) {
		this.miscExpense = miscExpense;
	}

	public ExpensePaymentStatus getExpensePaymentStatus() {
		return expensePaymentStatus;
	}

	public void setExpensePaymentStatus(ExpensePaymentStatus expensePaymentStatus) {
		this.expensePaymentStatus = expensePaymentStatus;
	}

    
}

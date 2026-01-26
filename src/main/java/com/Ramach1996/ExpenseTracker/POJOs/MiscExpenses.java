package com.Ramach1996.ExpenseTracker.POJOs;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "misc_expenses"/*,
    indexes = {
        @Index(name = "idx_misc_created_date", columnList = "created_date")
    }*/
)
public class MiscExpenses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long misc_id;   // PK & FK

    @Column(nullable = false,length=25)
    private String misc_name;

    @Column(nullable = false)
    private Double amount;

    @Column(name = "created_date", nullable = false)
    private LocalDate createdDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "expense_id",
        nullable=false,
        foreignKey = @ForeignKey(name = "fk_misc_expense")
    )
    private Expenses expense;

	public Long getMisc_id() {
		return misc_id;
	}

	public void setMisc_id(Long misc_id) {
		this.misc_id = misc_id;
	}

	public String getMisc_name() {
		return misc_name;
	}

	public void setMisc_name(String misc_name) {
		this.misc_name = misc_name;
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

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

    
}

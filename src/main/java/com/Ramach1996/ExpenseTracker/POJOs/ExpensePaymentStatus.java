package com.Ramach1996.ExpenseTracker.POJOs;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "expense_payment_status"/*,
    indexes = {
        @Index(name = "idx_expense_type_name", columnList = "type_name")
    }*/
)
public class ExpensePaymentStatus {
    @Id
    private long expense_id;
    @Column(name = "statusTime", nullable = false)
    private LocalDate statusTime;

    @OneToOne
    @MapsId
    @JoinColumn(
        name = "expense_id",
        nullable=false,
        foreignKey = @ForeignKey(name = "fk_payment_status")
    )
    private Expenses expense;

    private int status; //{ 1-paid, 2-unpaid, 3-FutureExpense, 4-Deleted} ==> 4 means, Rent 11K Deleted after 
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public LocalDate getStatusTime() {
		return statusTime;
	}
	public void setStatusTime(LocalDate statusTime) {
		this.statusTime = statusTime;
	}
	public Expenses getExpense() {
		return expense;
	}
	public void setExpense(Expenses expense) {
		this.expense = expense;
	}
	public long getExpense_id() {
		return expense_id;
	}
	public void setExpense_id(long expense_id) {
		this.expense_id = expense_id;
	}
}

package com.Ramach1996.ExpenseTracker.POJOs;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "expense_types"/*,
    indexes = {
        @Index(name = "idx_expense_type_name", columnList = "type_name")
    }*/
)
public class ExpenseTypes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ET_id;   // PK

    @Column(name = "type_name", nullable = false, unique = true, length = 25)
    private String typeName;   // planned, unplanned, misc

	public Long getET_id() {
		return ET_id;
	}

	public void setET_id(Long eT_id) {
		ET_id = eT_id;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

}

package com.Ramach1996.ExpenseTracker.Services;

import org.springframework.stereotype.Service;

@Service
public class CommanServices {

	public void print(String values) {
//		System.out.println("Values: "+values);
	}

	public void print(String[] values) {
		int i=0;
		for(String val : values)
			print((i++) +": "+val);
	}

	public void print(int size) {
//		print(String.valueOf(size));
	}

	public void print(Double amount) {
//		print(String.valueOf(size));
	}
}

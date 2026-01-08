
async function getCurrentMonthExpenses(){
	var monthPicker = document.getElementById("monthPicker");
	var monthValue = monthPicker.value;
	if(monthPicker){
		var monthValue = monthPicker.value;
	//	var values = value.split('-');
		var return_val = "";
		return_val = await getAjaxCall(
			"/getExpensesCount",
			"GET",
			{"values":monthValue},
			"application/JSON",
			return_val
		);
		var count = return_val.intVal;
		if(count > 0){
			return_val = "";
			return_val = await getAjaxCall(
				"/getExpenses",
				"GET",
				{"values":monthValue},
				"text/plain",
				""
			);
		}
	}
}
function persistExpenses(){
	var monthPicker = document.getElementById("monthPicker");

	var monthValue = monthPicker.value;
	var title = document.getElementById("title").value;
	var category = document.getElementById("category").value;
	var amount = document.getElementById("amount").value;
	var due_date = document.getElementById("due_date").value;
	getAlertMsg(": "+due_date);
	var type = document.getElementById("type").value;
	persistExpenses(monthValue,title,category,amount,type,due_date);
}
function persistExpenses(monthValue,title,category,amount,type,due_date){
	values = [monthValue,title,category,amount,type,due_date];
	getAlertMsg(": "+values);
	var return_val = "";
	return_val = getAjaxCall(
		"/persistExpenses",
		"GET",
		{"values":values},
//		values,
		"text/plain",
		return_val
	);
}
function loadIndividualJSFunctions(){
	getCurrentMonthExpenses();
}

$(function() {
	callCommonFunction();
});
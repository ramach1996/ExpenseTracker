
async function getCurrentMonthExpenses(){
	var monthPicker = document.getElementById("monthPicker");
	if(monthPicker){
		var monthValue = monthPicker.value;
//		getAlertMsg(monthValue);
		values = [monthValue,proMode];
		var return_val = "";
		return_val = "";
		return_val = await getAjaxCall(
			"/getExpenses",
			"GET",
			{"values":values},
			"application/JSON",
			return_val
		);
		loadExpenses(return_val);
	}
}
function loadExpenses(expenses_data){
//	loadTableData();
	var expenses_values = [];
	var count = 0;
	for(i=0;i<3;i++){
//		getAlertMsg(JSON.stringify(expenses_data[i]) + " - \nlength: " + expenses_data[i].length);
		var expenses = expenses_data[i];
		for(j in expenses){
			expenses_values[count] = [];
			expenses_values[count][0]=expenses[j]["name"];
			expenses_values[count][1]=expenses[j]["category"];
			expenses_values[count][2]=expenses[j]["type"];
			expenses_values[count][3]=expenses[j]["Amount"];
			var paymentStatus = expenses[j]["paymentStatus"];
//			getAlertMsg (expenses[j]["type"] + "-" + paymentStatus + "-" + proMode);
			if(expenses[j]["type"]==="planned" && (paymentStatus != "paid" || proMode === "enabled")){
				var pe_id = expenses[j]["pe_id"];
				var e_id =  expenses[j]["e_id"];
				/*if(e_id === null)
					expenses_values[count][4]= pe_id + "_null";
				else if(pe_id === null)
					expenses_values[count][4]= "null_" + e_id;
				else*/
					expenses_values[count][4]= paymentStatus + "_" + pe_id + "_"+ e_id;
			} else
				expenses_values[count][4]= "paid";
			if(proMode === "enabled"){
				var e_id =  expenses[j]["e_id"];
				expenses_values[count][5]= e_id;
				expenses_values[count][6]= e_id;
			}
			count++;
		}
	}
//	getAlertMsg(expenses_values);
	loadTableData("expensesTable",expenses_values);
	loadMiscExpenses(expenses_data[3]);
}
async function changePaymentStatus(p_id){
	paystatus = $("#"+p_id).prop("checked");
	values = p_id.split("_");
	pe_id = values[1];
	e_id = values[2];
	if(paystatus){
		paymentStatus = "paid";
	} else
		paymentStatus = "unpaid";
	values = [pe_id,e_id,paymentStatus];
//	getAlertMsg(values);
	return_val = "";
	await getAjaxCall(
		"/changePaymentStatus",
		"POST",
		JSON.stringify(values),
		"application/JSON",
		return_val
	);
	renderBody("body_div","/expenses.json");
}
function EditExpense(value){
	
}

function getCheckBox(value){
	values = value.split("_");
	let id = "PaymentId_" + values[1] + "_" + values[2];
	if(value.startsWith("paid"))
		payStatus = true;
	else
		payStatus = false;
//	getAlertMsg(payStatus +"-"+ value);
	let node = {};
	node.type = "input";
	node.attrs = {
	  type: "checkbox",
	  id: id,
	  onchange: "changePaymentStatus('"+id+"')",
	  checked: payStatus
	};
//	getAlertMsg(JSON.stringify(node));
	CheckBox = renderNode(node);
	//getAlertMsg(JSON.stringify(CheckBox));
	return CheckBox;
}

function loadTableData(Div_Name, rows){

	  const tbody =	document.getElementById(Div_Name);
//	  if (!tbody) return;
//	  getAlertMsg(rows);

	  // clear existing rows
	  tbody.innerHTML = "";

	  rows.forEach(row => {
	    const tr = document.createElement("tr");
		var type = ""; td_counter = 0;
	    Object.values(row).forEach(value => {
			if(type == "planned" && td_counter==4 && (value != "paid" || proMode === "enabled") ){
				const td = document.createElement("td");
				td.appendChild(getCheckBox(value));
				tr.appendChild(td);
			}
			else if(td_counter>4){
				const td = document.createElement("td");
				if(td_counter === 5)
					td.appendChild(getButtons("edit",value));
				else
					td.appendChild(getButtons("delete",value));
				tr.appendChild(td);
			}
			else{
				const td = document.createElement("td");
				td.textContent = value;
				tr.appendChild(td);
			}
			if(td_counter== 2)
				type=value;
		  td_counter++;
	    });
		
	    tbody.appendChild(tr);
	  });
	}

function getButtons(text, value){
	classes = "buttons";
	if(text === "edit"){
		text = "🖉";
		onClick = "EditExpense("+value+")";
	}
	else{
		text = "🗑️";
		onClick = "DeleteExpense("+value+")";
	}
	return getButton(text,classes,onClick);
}
function loadMiscExpenses(expenses){
	var expense = [];
	for(i in expenses){
		getAlertMsg(JSON.stringify(expenses[i]));
		expense[i] = [];
		expense[i][0] = expenses[i]["name"];
		expense[i][1] = expenses[i]["Amount"];
		if(proMode === "enabled"){
			expense[i][2] = expenses[i]["e_id"];
			expense[i][3] = expenses[i]["e_id"];
		}
	}
	loadMiscTableData("miscTable",expense);	
}
function loadMiscTableData(Div_Name, rows){

	  const tbody =	document.getElementById(Div_Name);
//	  if (!tbody) return;
//	  getAlertMsg(rows);

	  // clear existing rows
	  tbody.innerHTML = "";

	  rows.forEach(row => {
	    const tr = document.createElement("tr");
		var type = ""; td_counter = 0;
	    Object.values(row).forEach(value => {
			if(proMode==="enabled" && td_counter>1){
				const td = document.createElement("td");
				if(td_counter === 2)
					td.appendChild(getMiscButtons("edit",value));
				else
					td.appendChild(getMiscButtons("delete",value));
				tr.appendChild(td);
			}
			else{
				const td = document.createElement("td");
				td.textContent = value;
				tr.appendChild(td);
			}
		  td_counter++;
	    });
		
	    tbody.appendChild(tr);
	  });
}

	function getMiscButtons(text, value){
		classes = "buttons";
		if(text === "edit"){
			text = "🖉";
			onClick = "EditMiscExpense("+value+")";
		}
		else{
			text = "🗑️";
			onClick = "DeleteMiscExpense("+value+")";
		}
		return getButton(text,classes,onClick);
	}

function persistExpenses(){
	var monthPicker = document.getElementById("monthPicker");
	var monthValue = monthPicker.value;
	getToastMsg(monthValue);
	var title = document.getElementById("title").value;
	var category = document.getElementById("category").value;
	var amount = document.getElementById("amount").value;
	var due_date = document.getElementById("due_date").value;
	var type = document.getElementById("type").value;
	persistExpensesForValues(monthValue,title,category,amount,type,due_date);
	renderBody("body_div","/expenses.json");
}
function persistExpensesForValues(monthValue,title,category,amount,type,due_date){
	values = [monthValue,title,category,amount,type,due_date];
	var return_val = "";
	return_val = getAjaxCall(
		"/persistExpenses",
		"GET",
		{"values":values},
//		values,
		"text/plain",
		return_val
	);
	renderBody("body_div","/expenses.json");
}

function EnableProMode(){
	var proModeToggle = $('#proModeToggle').prop('checked');
	if(proModeToggle){
		proMode = 'enabled';
	}
	else{
		proMode = 'disabled';
	}
//	getAlertMsg(proMode);
	renderBody("body_div","/expenses.json");
}

function ChangeExpenseType(){
	
}

function loadIndividualJSFunctions(){
	getCurrentMonthExpenses();
}
function loadCommonFunctions(){
	renderHeader("header_div","/header.json");
	renderBody("body_div","/expenses.json");
}
$(function() {
	loadCommonFunctions();
});
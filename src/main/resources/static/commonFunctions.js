function getMonth(){
}

var proMode = 'disabled';
async function getAjaxCall(Url,Method,Data,Content,return_value){
	await $.ajax({
	    url: Url,
	    method: Method,
		data: Data,
		contentType: Content,
	    success: function (return_data) {
			return_value = return_data;
//			getAlertMsg("Return value:"+ JSON.stringify(return_value));
			return return_value;
	    },
	    error: function (err) {
			alert("Error" + err);
	    }
	});
	return return_value;
}

function getAlertMsg(Msg){
	alert(Msg);
}
function getToastMsg(msg){
	getToastMsg(msg, type, time);
}
function getToastMsg(msg, type, time){
	  const t = document.createElement("div");
	  t.className = `toast ${type}`;
	  t.textContent = msg;
	  t.style.setProperty("--d", `${time}ms`);
	  document.getElementById("toast").append(t);
	  setTimeout(() => t.remove(), time + 300);
}
function getButton( text, classes, onClick ) {
  const btn = document.createElement("button");
  btn.type = "button";
  btn.textContent = text;
  btn.className = classes;
  if (typeof onClick === "function") {
    btn.addEventListener("click", onClick);
  }

  return btn;
}
function renderHeader(div,JsonFile){
	fetch(JsonFile)
	  .then(res => res.json())
	  .then(schema => {
	    document.getElementById(div).replaceChildren(renderNode(schema));
		monthPicker.value = new Date().toISOString().slice(0, 7);
	  });
}
function renderBody(div,JsonFile){
	fetch(JsonFile)
	  .then(res => res.json())
	  .then(schema => {
	    document.getElementById(div).replaceChildren(renderNode(schema));
	  }).then(function(){
		loadIndividualJSFunctions();
	  });
}
function renderNode(node) {
	if ((node.class?.includes("pro-mode")) && proMode == 'disabled') {
	    return document.createDocumentFragment();
	}
    const el = document.createElement(node.type);

  // Attributes
  if (node.attrs) {
    Object.entries(node.attrs).forEach(([k, v]) => {
		if (k === "checked"){
//			getAlertMsg("Checkbox: " + k + "-" + v);
			el.checked = v === true; 
		}
		else 
		    el.setAttribute(k, v);
    });
  }

  // class / id
  if (node.class) el.className = node.class;
  if (node.id) el.id = node.id;

  // text
  if (node.text) el.textContent = node.text;

  if (node.type === "input" && el.hasAttribute("pattern")) {
    const rx = new RegExp(`^(${el.getAttribute("pattern")})*$`);

    el.addEventListener("beforeinput", e => {
      if (e.data && !rx.test(el.value + e.data)) {
        e.preventDefault();
      }
    });
  }
  // sortable column
  if (node.type === "th" && node.sortKey) {
    const btn = document.createElement("button");
    btn.textContent = "⇅";
    btn.style.marginLeft = "6px";
    btn.onclick = () => sortTable(node.sortKey, el.closest("table"));
    el.appendChild(btn);
  }

  // children
  if (node.children) {
    node.children.forEach(child => el.appendChild(renderNode(child)));
  }

  return el;
}
/* ================= SORT LOGIC ================= */

function sortTable(key, table) {
  const tbody = table.querySelector("tbody");
  const rows = Array.from(tbody.querySelectorAll("tr"));
  let asc = table.getAttribute("data-sort") !== "asc";

  rows.sort((a, b) => {
    const aText = a.querySelector(`[data-key='${key}']`)?.innerText || "";
    const bText = b.querySelector(`[data-key='${key}']`)?.innerText || "";
    return asc
      ? aText.localeCompare(bText, undefined, { numeric: true })
      : bText.localeCompare(aText, undefined, { numeric: true });
  });

  table.setAttribute("data-sort", asc ? "asc" : "desc");
  loadTableData(tbody,rows);
//  rows.forEach(r => tbody.appendChild(r));
}

const STORAGE_KEY = "expenseTracker_v16";

/* ================= LOAD / SAVE ================= */
function loadData() {
  return JSON.parse(localStorage.getItem(STORAGE_KEY)) || {
    planned: {},
    monthly: {}
  };
}

let data = loadData();

function save() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(data));
}

/* ================= ELEMENTS ================= */
const monthPicker   = document.getElementById("monthPicker");
const searchBox     = document.getElementById("searchBox");
const proModeToggle = document.getElementById("proModeToggle");
const expenseForm   = document.getElementById("expenseForm");
const typeSelect    = document.getElementById("type");

const unpaidTable   = document.getElementById("unpaidTable");
const paidTable     = document.getElementById("paidTable");
const miscTable     = document.getElementById("miscTable");
const miscSection   = document.getElementById("miscSection");

monthPicker.value = new Date().toISOString().slice(0, 7);

/* ================= UTILS ================= */
const today = () => new Date().toISOString().slice(0, 10);
const currentMonth = () => new Date().toISOString().slice(0, 7);
const isFutureMonth = m => m > currentMonth();
const confirmAction = msg => window.confirm(msg);

function ensureMonth(m) {
  if (!data.monthly[m]) {
    data.monthly[m] = {
      plannedStatus: {},
      unplanned: [],
      misc: []
    };
  }
}

/* ================= PRO MODE ================= */
proModeToggle.addEventListener("change", () => {
  document.body.classList.toggle("pro-mode-enabled", proModeToggle.checked);
  render();
});

/* ================= ADD EXPENSE ================= */
expenseForm.addEventListener("submit", e => {
  e.preventDefault();
  if (!confirmAction("Add this expense?")) return;

  const month = monthPicker.value;
  const type  = typeSelect.value;
  const id    = Date.now().toString();

  if (isFutureMonth(month) && type !== "planned") {
    alert("Unplanned / Misc expenses are not allowed for future months.");
    return;
  }

  if (type === "planned") {
    data.planned[id] = {
      title: title.value,
      category: category.value,
      amount: +amount.value,
      createdAt: today()
    };
  } else {
    ensureMonth(month);

    if (type === "unplanned") {
      data.monthly[month].unplanned.push({
        id,
        title: title.value,
        category: category.value,
        amount: +amount.value,
        date: today()
      });
    }

    if (type === "misc") {
      data.monthly[month].misc.push({
        id,
        title: title.value,
        amount: +amount.value,
        date: today()
      });
    }
  }

  save();
  expenseForm.reset();
  render();
});

/* ================= PAY ================= */
function togglePaid(id, month) {
  if (isFutureMonth(month)) return;
  if (!confirmAction("Mark this expense as paid?")) return;

  ensureMonth(month);
  data.monthly[month].plannedStatus[id] = {
    paid: true,
    paidDate: today()
  };

  save();
  render();
}

/* ================= EDIT / DELETE ================= */
function edit(type, month, id) {
  if (!proModeToggle.checked) return alert("Enable Pro Mode to edit");
  if (!confirmAction("Edit this expense?")) return;

  const item =
    type === "planned"
      ? data.planned[id]
      : data.monthly[month][type].find(e => e.id === id);

  const val = prompt("New amount", item.amount);
  if (!val || isNaN(val)) return;

  item.amount = +val;
  save();
  render();
}

function del(type, month, id) {
  if (!proModeToggle.checked) return alert("Enable Pro Mode to delete");
  if (!confirmAction("Delete this expense?")) return;

  if (type === "planned") {
    delete data.planned[id];
  } else {
    data.monthly[month][type] =
      data.monthly[month][type].filter(e => e.id !== id);
  }

  save();
  render();
}

/* ================= SUMMARY ================= */
function renderSummary(month) {
  let plannedPaid = 0;
  let plannedUnpaid = 0;
  let unplannedTotal = 0;
  let miscTotal = 0;

  ensureMonth(month);

  Object.entries(data.planned).forEach(([id, p]) => {
    if (p.createdAt.slice(0, 7) > month) return;

    const status = data.monthly[month].plannedStatus[id];
    if (status?.paid) plannedPaid += p.amount;
    else plannedUnpaid += p.amount;
  });

  if (!isFutureMonth(month)) {
    data.monthly[month].unplanned.forEach(e => unplannedTotal += e.amount);
    data.monthly[month].misc.forEach(e => miscTotal += e.amount);
  }

  const total = plannedPaid + plannedUnpaid + unplannedTotal + miscTotal;

  sumTotal.innerText = `₹${total}`;
  sumPlannedPaid.innerText = `₹${plannedPaid}`;
  sumPlannedUnpaid.innerText = `₹${plannedUnpaid}`;
  sumUnplanned.innerText = `₹${unplannedTotal}`;
  sumMisc.innerText = `₹${miscTotal}`;
}

/* ================= RENDER ================= */
function render() {
  const month = monthPicker.value;
  const q = searchBox.value.toLowerCase();

  unpaidTable.innerHTML = "";
  paidTable.innerHTML = "";
  miscTable.innerHTML = "";
  miscSection.style.display = "none";

  ensureMonth(month);

  /* ---------- PLANNED ---------- */
  Object.entries(data.planned).forEach(([id, p]) => {
    if (p.createdAt.slice(0, 7) > month) return;

    if (
      !p.title.toLowerCase().includes(q) &&
      !p.category.toLowerCase().includes(q)
    ) return;

    const status = data.monthly[month].plannedStatus[id];
    const isPaid = Boolean(status?.paid);

    const showCheckbox =
      proModeToggle.checked &&
      !isPaid &&
      !isFutureMonth(month);

    const row = `
      <tr class="${isPaid ? "paid" : ""}">
        <td>${p.title}</td>
        <td>${p.category}</td>
        <td>Planned</td>
        <td>${p.amount}</td>
        <td>
          ${
            showCheckbox
              ? `<input class="pay-checkbox" type="checkbox"
                   onchange="togglePaid('${id}','${month}')">
                 <span class="pay-text"> Mark as Paid </span>`
              : `<span class="pay-text">${isPaid ? "PAID" : "UNPAID"}</span>`
          }
        </td>
        <td class="col-edit"><button onclick="edit('planned',null,'${id}')">✏</button></td>
        <td class="col-delete"><button onclick="del('planned',null,'${id}')">🗑</button></td>
      </tr>
    `;

    (isPaid ? paidTable : unpaidTable).innerHTML += row;
  });

  if (isFutureMonth(month)) {
    renderSummary(month);
    return;
  }

  /* ---------- UNPLANNED ---------- */
  data.monthly[month].unplanned.forEach(e => {
    paidTable.innerHTML += `
      <tr class="paid">
        <td>${e.title}</td>
        <td>${e.category}</td>
        <td>Unplanned</td>
        <td>${e.amount}</td>
        <td>PAID</td>
        <td class="col-edit"><button onclick="edit('unplanned','${month}','${e.id}')">✏</button></td>
        <td class="col-delete"><button onclick="del('unplanned','${month}','${e.id}')">🗑</button></td>
      </tr>
    `;
  });

  /* ---------- MISC ---------- */
  const miscList = data.monthly[month].misc;
  if (miscList.length) {
    miscSection.style.display = "block";

    const miscSum = miscList.reduce((s, e) => s + e.amount, 0);

    paidTable.innerHTML += `
      <tr class="paid misc-summary">
        <td>Misc</td>
        <td>-</td>
        <td>Misc</td>
        <td>${miscSum}</td>
        <td>PAID</td>
        <td class="col-edit">-</td>
        <td class="col-delete">-</td>
      </tr>
    `;

    miscList.forEach(e => {
      miscTable.innerHTML += `
        <tr>
          <td>${e.title}</td>
          <td>${e.amount}</td>
          <td>${e.date}</td>
          <td class="col-edit"><button onclick="edit('misc','${month}','${e.id}')">✏</button></td>
          <td class="col-delete"><button onclick="del('misc','${month}','${e.id}')">🗑</button></td>
        </tr>
      `;
    });
  }

  renderSummary(month);
}

/* ================= EVENTS ================= */
monthPicker.addEventListener("change", render);
searchBox.addEventListener("input", render);

/* ================= INIT ================= */
render();

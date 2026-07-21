document.getElementById("searchExpense").addEventListener("input", filterExpenses);
document.getElementById("categoryFilter").addEventListener("change", filterExpenses);
document.getElementById("dateFilter").addEventListener("change", filterExpenses);

function filterExpenses() {
    let searchValue = document.getElementById("searchExpense").value.toLowerCase();
    let categoryValue = document.getElementById("categoryFilter").value.toLowerCase();
    let dateValue = document.getElementById("dateFilter").value;

    let rows = document.querySelectorAll(".expense-row");

    rows.forEach(row => {
        let title = row.querySelector(".title").textContent.toLowerCase();
        let category = row.querySelector(".category").textContent.toLowerCase();
        let date = row.querySelector(".date").textContent.trim();

        let searchMatch = title.includes(searchValue);
        let categoryMatch = categoryValue === "" || category === categoryValue;
        let dateMatch = dateValue === "" || date === dateValue;

        if (searchMatch && categoryMatch && dateMatch) {
            row.style.display = "";
        } else {
            row.style.display = "none";
        }
    });
}/**
 * 
 */
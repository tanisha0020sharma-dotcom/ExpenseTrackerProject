//alert("Edit JS loaded");
function editRow(button) 
{
	//alert("Edit clicked");
    let row = button.closest("tr");
    let id = row.dataset.id;

    if (button.textContent.trim() === "Edit") {

        let title = row.querySelector(".title");
        let amount = row.querySelector(".amount");
        let date = row.querySelector(".date");
        let category = row.querySelector(".category");

        title.innerHTML = `<input type="text" class="form-control" value="${title.textContent.trim()}">`;
        amount.innerHTML = `<input type="number" step="any" class="form-control" value="${amount.textContent.trim()}">`;
        date.innerHTML = `<input type="date" class="form-control" value="${date.textContent.trim()}">`;
        category.innerHTML = `<input type="text" class="form-control" value="${category.textContent.trim()}">`;

		button.textContent = "Update";
    }
    else {
        let title = row.querySelector(".title input").value;
        let amount = row.querySelector(".amount input").value;
        let date = row.querySelector(".date input").value;
        let category = row.querySelector(".category input").value;

        let form = document.createElement("form");
        form.method = "post";
        form.action = "UpdateExpenseServlet";

        form.innerHTML = `
            <input type="hidden" name="id" value="${id}">
            <input type="hidden" name="title" value="${title}">
            <input type="hidden" name="amount" value="${amount}">
            <input type="hidden" name="expenseDate" value="${date}">
            <input type="hidden" name="category" value="${category}">
        `;

        document.body.appendChild(form);
        form.submit();
    }
}
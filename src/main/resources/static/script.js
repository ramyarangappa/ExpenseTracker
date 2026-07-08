// Validate Expense Form
function validateExpenseForm() {

    let amount = document.getElementById("amount").value.trim();
    let category = document.getElementById("category").value;
    let date = document.getElementById("date").value;

    // Validate Amount
    if (amount === "") {
        alert("Please enter the expense amount.");
        return false;
    }

    if (isNaN(amount) || Number(amount) <= 0) {
        alert("Amount must be greater than 0.");
        return false;
    }

    // Validate Category
    if (category === "") {
        alert("Please select a category.");
        return false;
    }

    // Validate Date
    if (date === "") {
        alert("Please select a date.");
        return false;
    }

    return true;
}

// Validate Login / Signup Form
function validateAuthForm() {

    let username = document.getElementById("username").value.trim();
    let password = document.getElementById("password").value.trim();

    if (username === "") {
        alert("Please enter a username.");
        return false;
    }

    if (password === "") {
        alert("Please enter a password.");
        return false;
    }

    if (password.length < 6) {
        alert("Password must be at least 6 characters long.");
        return false;
    }

    return true;
}

// Delete Confirmation
function confirmDelete() {
    return confirm("Are you sure you want to delete this expense?");
}

// Success Message (Optional)
function showSuccess(message) {
    alert(message);
}

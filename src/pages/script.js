document.getElementById("loginForm").addEventListener("submit", function(e){
    e.preventDefault();

    const username = this.username.value.trim();
    const password = this.password.value.trim();
    const errorMsg = document.getElementById("errorMsg");

    if(!username || !password) {
        errorMsg.textContent = "Please fill all fields!";
        return;
    }

    fetch('/api/auth/login', {  // Make sure your backend API matches this path
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
    })
    .then(response => {
        if(!response.ok) throw new Error("Invalid credentials");
        return response.json();
    })
    .then(data => {
        if(data.token) {
            localStorage.setItem("token", data.token);
            window.location.href = "/dashboard"; // redirect after login
        } else {
            errorMsg.textContent = "Login failed!";
        }
    })
    .catch(err => {
        errorMsg.textContent = err.message;
    });
});

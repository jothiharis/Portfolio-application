document.getElementById('loginForm').addEventListener('submit', async function(e){
    e.preventDefault();

    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;

    try {
        const response = await fetch('/api/auth/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password })
        });

        if(response.ok){
            const data = await response.json();
            localStorage.setItem('token', data.token); // save JWT
            window.location.href = '/pages/dashboard.html'; // redirect to dashboard
        } else {
            document.getElementById('error-msg').innerText = 'Invalid credentials!';
        }
    } catch (err) {
        console.error(err);
        document.getElementById('error-msg').innerText = 'Server error, try again.';
    }
});

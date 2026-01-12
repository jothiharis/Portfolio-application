import React from "react";
import "../css/Auth.css";

function Login() {
  return (
    <div className="auth-container">
      <h2>Login</h2>

      <form className="auth-form">
        <input type="email" placeholder="Email" />
        <input type="password" placeholder="Password" />

        <button type="submit">Login</button>
      </form>
    </div>
  );
}

export default Login;

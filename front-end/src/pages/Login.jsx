import "./Login.css";
import { useState } from "react";

const EMAIL_REGEX = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/;

export default function Login() {
  const [pswd, setPswd] = useState(false); // This is for hide/show in Password visibility
  const [password,setPassword]=useState("");
  const [email,setEmail]=useState("");

  function togglePassword() {
    setPswd(!pswd);
  }

  function emailValidation() {
    setEmail(document.getElementById('email').value);
  }
  function pswdStoring(){
    setPassword(document.getElementById("password").value);
    
  }
   const handleSubmit = async (e) => {
    e.preventDefault();
    
      const res = await fetch("http://localhost:8080/api/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password }),
      });
      const message = await res.text();
      if (!res.ok) throw new Error(message);
      alert(message);
   
  };

  return (
    <div className="login-card">
      <div className="text-center mb-4">
        <h2 className="login-title">Welcome Back!</h2>
        <p className="text-muted">Please login to your account</p>
      </div>

      {(email!="") && (!EMAIL_REGEX.test(email)) && (
      <div class="alert alert-danger" role="alert">
        Enter Valid Email Id
      </div>)}

      <form onSubmit={handleSubmit}>
        {/* Email */}
        <div className="mb-3">
          <label className="form-label">Email Address</label>
          <input
            id="email"
            type="email"
            className="form-control"
            placeholder="Enter your email"
            onChange={emailValidation}
            required
          />
        </div>
        <div className="mb-3">
          <label className="form-label">Password</label>
          <div className="input-group">
            <input
              type={pswd ? "text" : "password"}
              className="form-control"
              id="password"
              placeholder="Enter your password"
              onChange={pswdStoring}
              required
            />

            <button
              className="btn btn-outline-secondary"
              type="button"
              onClick={togglePassword}
            >
              {pswd ? "Hide" : "Show"}
            </button>
          </div>
          <br />
          <div className="d-flex justify-content-between mb-4">
            <div className="form-check">
              <input
                type="checkbox"
                className="form-check-input"
                id="remember"
              />
              <label className="form-check-label" htmlFor="remember">
                Remember Me
              </label>
            </div>

            <a href="#">Forgot Password?</a>
          </div>

          {/* Login Button */}
          <div className="d-grid">
            <button type="submit" className="btn btn-login">
              Login
            </button>
          </div>
        </div>
      </form>
      <div className="text-center mt-4">
        <p className="text-muted">
          Don't have an account?
          <a href="#">Sign Up</a>
        </p>
      </div>
    </div>
  );
};
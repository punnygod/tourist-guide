document.getElementById("loginForm").addEventListener("submit", async (e) => {
  e.preventDefault();

  const email = document.getElementById("email").value.trim();
  const password = document.getElementById("password").value.trim();

  try {
    const res = await fetch("http://localhost:8080/api/auth/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email, password }),
    });

    const data = await res.json();

    if (!res.ok) {
      document.getElementById("error").textContent = data.message || "Login failed";
      return;
    }

    alert("Login successful!");
    window.location.href = "http://127.0.0.1:5500/frontend/home.html"; // change target page
  } catch (err) {
    document.getElementById("error").textContent = "Server error, please try again";
  }
});

document.addEventListener("DOMContentLoaded", () => {
    const formulario = document.getElementById("login");
    formulario.addEventListener("submit", async (e) => {
        e.preventDefault();
        const usuario = {
            username : document.getElementById("loginuser").value,
            password : document.getElementById("password").value
        };
        try {
            const response = await apiFetch(`/auth/login`, {
                method: "POST",
                auth: false,
                body: JSON.stringify(usuario)
            });

            if (response.ok) {
                // Guardar los tokens
                const data = await response.json();
                localStorage.setItem("token", data.accessToken);
                localStorage.setItem("tokenRefresh", data.refreshToken);

                console.log("token:", data.accessToken);
                console.log("tokenRefresh:", data.refreshToken);
                alert("Inicio de Sesion correcto");
                window.location.href = "index.html";
            } else {
                alert("Error al ingresar al sistema");
            }
        } catch (error) {

            console.error("Error:", error);
        }
    });
});

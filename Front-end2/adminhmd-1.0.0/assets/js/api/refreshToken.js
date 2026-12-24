async function refreshToken() {

    const refresh = localStorage.getItem("refreshToken");

    if (!refresh) {
        localStorage.removeItem("token");
        throw new Error("No existe un refresh token");
    }

    const response = await apiFetch("/auth/refresh", {
        method: "POST",
        tokenType: "refresh"
    });

    if (!response.ok) {

        if (response.status === 401 || response.status === 403) {
            localStorage.removeItem("token");
            localStorage.removeItem("tokenRefresh");
        }

        throw new Error("No se pudo renovar el token");
    }

    const data = await response.json();
    
    if (!data.accessToken || !data.refreshToken) {
        throw new Error("Respuesta de renovación inválida");
    }

    localStorage.setItem("token", data.accessToken);
    localStorage.setItem("tokenRefresh", data.refreshToken);

    return data;
}
let refreshPromise = null;

async function apiFetch(endpoint, options = {}) {

    const {
        auth = true,
        tokenType = "access",
        ...fetchOptions
    } = options;

    const headers = {
        ...fetchOptions.headers
    };

    // Seleccionar el token correspondiente
    if (auth) {

        const tokenKey = tokenType === "refresh"
            ? "tokenRefresh"
            : "token";

        const token = localStorage.getItem(tokenKey);

        if (token) {
            headers.Authorization = `Bearer ${token}`;
        }
    }

    // Configurar Content-Type
    if (
        fetchOptions.body &&
        !(fetchOptions.body instanceof FormData)
    ) {
        headers["Content-Type"] = "application/json";
    }

    // Primera petición HTTP
    const response = await fetch(`${API_URL}${endpoint}`, {
        ...fetchOptions,
        headers
    });

    // Comprobar si debemos renovar el access token
    if (
        response.status !== 401 ||
        !auth ||
        tokenType !== "access"
    ) {
        return response;
    }

    // Evitar renovaciones simultáneas
    if (!refreshPromise) {
        refreshPromise = refreshToken()
            .finally(() => {
                refreshPromise = null;
            });
    }

    // Esperar a que termine la renovación
    await refreshPromise;

    // Recuperar el nuevo access token
    const newToken = localStorage.getItem("token");

    // Preparar los encabezados para reintentar
    const retryHeaders = {
        ...headers,
        Authorization: `Bearer ${newToken}`
    };

    // Reintentar la petición original
    return fetch(`${API_URL}${endpoint}`, {
        ...fetchOptions,
        headers: retryHeaders
    });
}

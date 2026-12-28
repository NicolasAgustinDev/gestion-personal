async function obtenerCategorias() {
    try {
        const response = await apiFetch("/categoria");

        if (!response.ok) {
            throw new Error(`Error HTTP: ${response.status}`);
        }

        const categorias = await response.json();

        return categorias;

    } catch (error) {
        console.error("Error al obtener categorías:", error);
        throw error;
    }
}

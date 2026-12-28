async function obtenerEmpleados() {
    try {
        const response = await apiFetch(`/employees`);
        
        if (!response.ok) {
            throw new Error(`Error HTTP: ${response.status}`);
        }
        
        const empleados = await response.json();

        return empleados;

    } catch (error) {
        console.error("Error al obtener empleados:", error);
    }
}
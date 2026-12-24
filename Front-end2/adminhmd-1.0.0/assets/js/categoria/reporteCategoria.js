document.addEventListener("DOMContentLoaded", () => {
    reporteCategoria();
})

async function reporteCategoria() {

    const response = await apiFetch(`/categoria/reporte`, {
            method: "GET"
    });
    if (!response.ok) {
        throw new Error(`Error HTTP: ${response.status}`);
    }
    const categorias = await response.json();
    document.getElementById("totalEmpleados").textContent=categorias.totalCategorias;
    document.getElementById("empleadosActivos").textContent=categorias.totalCategoriasActivas;
    document.getElementById("empleadosInactivos").textContent=categorias.totalCategoriasInactivas;
}
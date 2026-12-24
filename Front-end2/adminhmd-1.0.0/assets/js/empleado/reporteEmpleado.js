document.addEventListener("DOMContentLoaded", () => {
    reporteEmpleado();
})

async function reporteEmpleado(){

    const response = await apiFetch("/employees/reporte" , {
        method: "GET",
    });

    if (!response.ok) {
        throw new Error(`Error HTTP: ${response.status}`);
    }
    const empleados = await response.json();
    document.getElementById("empleadosTotal").textContent=empleados.totalEmpleados;
    document.getElementById("empleadosActivos").textContent=empleados.totalEmpleadosActivos;
    document.getElementById("empleadosInactivos").textContent=empleados.totalEmpleadosInactivos;
}
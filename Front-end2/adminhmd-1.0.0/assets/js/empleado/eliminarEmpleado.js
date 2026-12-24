// ========================================== 
//  EVENTO DE FORMULARIO
//  ==========================================
document.addEventListener("DOMContentLoaded", () => {
    obtenerEmpleados();
});
// ========================================== 
//  ELIMINAR EMPLEADO  
//  ==========================================
async function eliminarEmpleado(id){
    try{

        
        // Confirmación antes de Eliinar
        const confirmar = confirm( "¿Estás seguro de que querés eliminar este empleado?" );

        if(!confirmar){
            return;
        }

        
        const response = await apiFetch(`/employees/${id}` ,{
            method : "DELETE"
        });
        if (response.ok) {
            alert("Empleado eliminado correctamente");
            obtenerEmpleados();
        } else {
            alert("Error al Eliminar empleado");
            alert("Ocurrió un error al comunicarse con el servidor");
        }
    } catch (error) {
        console.error("Error:", error);
    }
}

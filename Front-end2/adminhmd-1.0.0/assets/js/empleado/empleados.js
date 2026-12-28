document.addEventListener("DOMContentLoaded", () => {
    mostrarEmpleados();
    // ========================================== 
    // EVENTOS DE LOS BOTONES DE EMPLEADOS 
    // ==========================================

    document.addEventListener("click", (e) => {
        const botonEditar = e.target.closest(".btn-editar");
        
        if (botonEditar) {
            cargarSelectCategorias();
            const id = botonEditar.dataset.id;
            getEmpleado(id);
            return;
        }

        const botonEliminar = e.target.closest(".btn-eliminar");

        if (botonEliminar) {
            const id = botonEliminar.dataset.id;
            eliminarEmpleado(id);
        }
    })
});

async function mostrarEmpleados() {
    try{
        const tabla = document.getElementById("tablaEmpleados");
        const categorias = await obtenerCategorias();
        const empleados = await obtenerEmpleados();

        tabla.innerHTML = "";

        empleados.forEach(empleado => {
            const categoria = categorias.find(c =>
                    c.id === empleado.categoriaId
                );

            tabla.innerHTML += `
                <tr>
                    <td>${empleado.nombre}</td>
                    <td>${empleado.apellido}</td>
                    <td>${empleado.dni}</td>
                    <td>
                        ${
                            empleado.sueldo
                                ? `$${empleado.sueldo.toLocaleString("es-AR")}`
                                : "Sin sueldo"
                        }
                    </td>
                    <td>${empleado.telefono}</td>
                    <td class="email-cell">${empleado.email}</td>
                    <td class="categoria">
                        ${
                            categoria ? categoria.descripcion : "Sin categoría"
                        }
                    </td>
                    <td class="text-end" >${empleado.fechaingreso}</td>
                    <td>
                        ${
                            empleado.estado
                                ? '<span class="badge bg-success">Activo</span>'
                                : '<span class="badge bg-danger">Inactivo</span>'
                        }
                    </td>
                    <td class="text-end">
                        <div>
                            <button 
                                class="btn btn-warning btn-sm btn-editar"
                                data-bs-toggle="modal"
                                data-bs-target="#modalEditar"
                                data-id="${empleado.id}"
                            >
                            Editar
                            </button>
                            <button
                                class="btn btn-danger btn-sm btn-eliminar"
                                data-id="${empleado.id}"
                            >
                            Eliminar
                            </button>
                        </div>   
                    </td>
                </tr>
            `;
        });
    }
    catch(error){
        console.error("Ocurrio un error al construir la tabla", error);
    }

}

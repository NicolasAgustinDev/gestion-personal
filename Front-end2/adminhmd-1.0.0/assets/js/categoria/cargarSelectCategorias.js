async function cargarSelectCategorias() {
    try{
        const categorias = await obtenerCategorias();
        const select =
            document.getElementById(
                "categoria"
        );
        select.innerHTML = '<option value="">Seleccione</option>';

        categorias.forEach(categoria => {
            select.innerHTML += `
                <option value="${categoria.id}">
                    ${categoria.descripcion}
                </option>
            `;
        })

    
    }catch(error){
        console.error("Error al cargar el select:", error);
    }
    
}
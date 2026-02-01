const API = "http://localhost:9090/api/poliza";
const tabla = document.getElementById("tablaPropietarios");
const resultadoDiv = document.getElementById("resultado");

const nombre = document.getElementById("nombre");
const edad = document.getElementById("edad");
const accidentes = document.getElementById("accidentes");
const valorAuto = document.getElementById("valorAuto");
const modelo = document.getElementById("modelo");

// ================= CALCULAR =================
document.getElementById("polizaForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const data = {
        nombre: nombre.value,
        edad: Number(edad.value),
        accidentes: Number(accidentes.value),
        valorAuto: Number(valorAuto.value),
        modelo: modelo.value
    };

    const resp = await fetch(API, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });

    const res = await resp.json();

    resultadoDiv.innerHTML = `
        <h3>Resultado</h3>
        <p><strong>Propietario:</strong> ${res.propietario}</p>
        <p><strong>Costo:</strong> $${res.costoTotal.toFixed(2)}</p>
    `;

    cargarPropietarios();
});

// ================= LISTAR =================
async function cargarPropietarios() {
    const resp = await fetch(`${API}/propietarios`);
    const data = await resp.json();

    tabla.innerHTML = "";

    data.forEach(p => {
        tabla.innerHTML += `
            <tr id="fila-${p.id}">
                <td>
                    <input class="table-input" value="${p.nombre}" disabled>
                </td>
                <td>
                    <input class="table-input" id="edad-${p.id}" type="number" value="${p.edad}" disabled>
                </td>
                <td>
                    <input class="table-input" id="accidentes-${p.id}" type="number" value="${p.accidentes}" disabled>
                </td>
                <td>
                    <input class="table-input" id="valor-${p.id}" type="number" value="${p.automovil ? p.automovil.valor: ''}" disabled>
                </td>
                <td>
                    <select class="table-input" id="modelo-${p.id}" disabled>
                        <option value="A" ${p.automovil?.modelo === "A" ? "selected" : ""}>A</option>
                        <option value="B" ${p.automovil?.modelo === "B" ? "selected" : ""}>B</option>
                        <option value="C" ${p.automovil?.modelo === "C" ? "selected" : ""}>C</option>
                    </select>
                </td>
                
                <td class="actions">
                    <button class="edit" onclick="habilitarEdicion(${p.id})">✏️</button>
                    <button class="save" onclick="guardar(${p.id})" style="display:none">💾</button>
                    <button class="cancel" onclick="cancelar(${p.id})" style="display:none">❌</button>
                    <button class="delete" onclick="eliminar(${p.id})">🗑</button>
                </td>
            </tr>
        `;
    });
}

function habilitarEdicion(id) {
    document.getElementById(`edad-${id}`).disabled = false;
    document.getElementById(`accidentes-${id}`).disabled = false;
    document.getElementById(`valor-${id}`).disabled = false;
    document.getElementById(`modelo-${id}`).disabled = false;

    toggleBotones(id, true);
}

//Funcion Guardar
async function guardar(id) {
    const body = {
        edad: document.getElementById(`edad-${id}`).value,
        accidentes: Number(document.getElementById(`accidentes-${id}`).value),
        valorAuto: Number(document.getElementById(`valor-${id}`).value),
        modelo: document.getElementById(`modelo-${id}`).value
    };

    const resp = await fetch(`${API}/propietario/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body)
    });

    if(!resp.ok){
        alert("Error al actualizar");
        return;
    }

    cargarPropietarios();
}

function cancelar(id) {
    cargarPropietarios();
}

function toggleBotones(id, editando) {
    const fila = document.getElementById(`fila-${id}`);
    const botones = fila.querySelectorAll("button");

    botones.forEach(btn => {
        if (btn.classList.contains("edit") || btn.classList.contains("delete")) {
            btn.style.display = editando ? "none" : "inline-block";
        } else {
            btn.style.display = editando ? "inline-block" : "none";
        }
    });
}

// ================= ELIMINAR =================
async function eliminar(id) {
    if (!confirm("¿Eliminar propietario?")) return;

    await fetch(`${API}/propietario/${id}`, {
        method: "DELETE"
    });

    cargarPropietarios();
}

// INIT
cargarPropietarios();

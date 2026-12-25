let selectedAlbumId = null;

const headers = () => ({
    "Content-Type": "application/json",
    "X-Usuario": document.getElementById("usuarioInput").value || "sistema-ipss"
});

function showToast(msg) {
    const t = document.getElementById("toast");
    t.textContent = msg;
    t.classList.remove("hidden");
    setTimeout(() => t.classList.add("hidden"), 2800);
}

async function loadAlbums() {
    const res = await fetch("/api/albums");
    const albums = await res.json();
    const list = document.getElementById("albumList");
    list.innerHTML = "";
    albums.forEach(a => {
        const div = document.createElement("div");
        div.className = "album-item" + (a.id === selectedAlbumId ? " active" : "");
        div.innerHTML = `<h3>${a.nombre}</h3>
            <div class="album-meta">Lanzamiento: ${a.fechaLanzamiento} · Esperadas: ${a.totalLaminasEsperadas} · Registradas: ${a.totalLaminasRegistradas}</div>
            <div class="album-meta">Tipos: ${a.tipoLaminas}</div>`;
        div.onclick = () => selectAlbum(a);
        list.appendChild(div);
    });
    if (!selectedAlbumId && albums.length > 0) {
        selectAlbum(albums[0]);
    }
}

async function selectAlbum(album) {
    selectedAlbumId = album.id;
    document.getElementById("selectedAlbumTitle").textContent = `2. Álbum: ${album.nombre}`;
    await Promise.all([loadLaminas(album.id), loadFaltantes(album.id), loadRepetidas(album.id), loadAuditoria()]);
    const items = document.querySelectorAll(".album-item");
    items.forEach(el => el.classList.toggle("active", el.querySelector("h3").textContent === album.nombre));
}

async function loadLaminas(albumId) {
    const res = await fetch(`/api/albums/${albumId}/laminas`);
    const data = await res.json();
    const tbody = document.getElementById("laminasBody");
    tbody.innerHTML = data.map(l => `
        <tr>
            <td><strong>#${l.numero}</strong></td>
            <td>${l.nombre}</td>
            <td>${l.tipo}</td>
            <td>${l.cantidad}</td>
            <td>${l.cantidadRepetidas}</td>
            <td><span class="badge ${l.estado === 'REPETIDA' ? 'badge-rep' : 'badge-ok'}">${l.estado}</span></td>
            <td>${l.fotoRuta ? 'Cargada' : 'Sin foto'}</td>
        </tr>`).join("");
}

async function loadFaltantes(albumId) {
    const res = await fetch(`/api/albums/${albumId}/laminas/faltantes`);
    const d = await res.json();
    document.getElementById("faltantesBox").innerHTML = `
        <strong>Total esperadas:</strong> ${d.totalLaminasEsperadas} · <strong>Faltantes:</strong> ${d.totalFaltantes}
        <div class="chips">${d.numerosFaltantes.map(n => `<span class="chip">#${n}</span>`).join("")}</div>`;
}

async function loadRepetidas(albumId) {
    const res = await fetch(`/api/albums/${albumId}/laminas/repetidas`);
    const d = await res.json();
    const rows = d.repetidas.map(r => `<tr><td>#${r.numero}</td><td>${r.nombre}</td><td>${r.tipo}</td><td>${r.cantidadTotal}</td><td><strong>${r.cantidadRepetidas}</strong></td></tr>`).join("");
    document.getElementById("repetidasBox").innerHTML = `
        <p><strong>Láminas distintas repetidas:</strong> ${d.totalLaminasDistintasRepetidas} · <strong>Total copias para intercambio:</strong> ${d.totalCopiasRepetidas}</p>
        <table class="data-table"><thead><tr><th>N°</th><th>Nombre</th><th>Tipo</th><th>Total</th><th>Repetidas</th></tr></thead><tbody>${rows}</tbody></table>`;
}

async function loadAuditoria() {
    const res = await fetch("/api/auditoria");
    const logs = await res.json();
    document.getElementById("auditoriaBody").innerHTML = logs.map(l => `
        <tr>
            <td>${l.entidad}</td>
            <td><span class="badge badge-action">${l.accion}</span></td>
            <td>${l.detalle}</td>
            <td>${l.usuario}</td>
            <td>${l.fechaHora.replace("T", " ").substring(0, 19)}</td>
        </tr>`).join("");
}

document.getElementById("albumForm").addEventListener("submit", async e => {
    e.preventDefault();
    const body = {
        nombre: document.getElementById("albumNombre").value,
        fechaLanzamiento: document.getElementById("albumFecha").value,
        tipoLaminas: document.getElementById("albumTipos").value,
        totalLaminasEsperadas: Number(document.getElementById("albumTotal").value)
    };
    const res = await fetch("/api/albums", { method: "POST", headers: headers(), body: JSON.stringify(body) });
    if (res.ok) {
        showToast("Álbum creado correctamente");
        document.getElementById("albumNombre").value = "";
        await loadAlbums();
        await loadAuditoria();
    } else {
        const err = await res.json();
        showToast(err.mensaje || "Error al crear álbum");
    }
});

document.getElementById("laminaForm").addEventListener("submit", async e => {
    e.preventDefault();
    if (!selectedAlbumId) return;
    const body = {
        numero: Number(document.getElementById("lamNum").value),
        nombre: document.getElementById("lamNombre").value,
        tipo: document.getElementById("lamTipo").value,
        cantidad: Number(document.getElementById("lamCant").value)
    };
    const res = await fetch(`/api/albums/${selectedAlbumId}/laminas`, { method: "POST", headers: headers(), body: JSON.stringify(body) });
    if (res.ok) {
        showToast("Lámina agregada");
        document.getElementById("lamNum").value = "";
        document.getElementById("lamNombre").value = "";
        await selectAlbum({ id: selectedAlbumId, nombre: document.getElementById("selectedAlbumTitle").textContent.replace("2. Álbum: ", "") });
    } else {
        const err = await res.json();
        showToast(err.mensaje || "Error al agregar lámina");
    }
});

document.querySelectorAll(".tab").forEach(btn => {
    btn.addEventListener("click", () => {
        document.querySelectorAll(".tab").forEach(b => b.classList.remove("active"));
        document.querySelectorAll(".tab-panel").forEach(p => p.classList.remove("active"));
        btn.classList.add("active");
        document.getElementById("tab-" + btn.dataset.tab).classList.add("active");
    });
});

loadAlbums();
loadAuditoria();

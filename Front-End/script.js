document.addEventListener("DOMContentLoaded", () => {

  // 👇 tudo o que você já tem no script.js entra aqui dentro

  async function listarContatos() {
    const container = document.getElementById("container");
    container.innerHTML = "<p>Carregando contatos...</p>";

    try {
      const response = await fetch("http://localhost:8080/api/contatos/listarContatos");
      if (!response.ok) throw new Error("Erro ao carregar contatos");

      const contatos = await response.json();
      console.log("📥 Contatos recebidos:", contatos);

      if (contatos.length === 0) {
        container.innerHTML = "<p>Nenhum contato cadastrado.</p>";
        return;
      }

      container.innerHTML = contatos.map(c => `
        <div class="contato">
          <img src="${c.foto}" alt="${c.nome}" class="foto">
          <h3>${c.nome}</h3>
          <p>📞 ${c.telefone}</p>
          <p>✉️ ${c.emeil ?? "—"}</p>
          <button onclick="deletarContato(${c.id})">Excluir</button>
        </div>
      `).join("");

    } catch (error) {
      console.error("❌ Erro:", error);
      container.innerHTML = "<p>Erro ao carregar contatos 😞</p>";
    }
  }

  // Função para excluir
  async function deletarContato(id) {
    if (!confirm("Deseja excluir este contato?")) return;

    try {
      const response = await fetch(`http://localhost:8080/api/contatos/deletar/${id}`, { method: "DELETE" });
      if (!response.ok) throw new Error("Erro ao excluir contato");

      alert("Contato excluído!");
      listarContatos();

    } catch (error) {
      console.error("❌ Erro ao excluir:", error);
      alert("Erro ao excluir contato");
    }
  }

  // Função para adicionar
  document.getElementById("formContato").addEventListener("submit", async (e) => {
    e.preventDefault();

    const contato = {
      nome: document.getElementById("nome").value,
      telefone: document.getElementById("telefone").value,
      emeil: document.getElementById("email").value,
      favorito: document.getElementById("favorito").checked,
      foto: document.getElementById("foto").value
    };

    try {
      const response = await fetch("http://localhost:8080/api/contatos/CadastrarContato", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(contato)
      });

      if (!response.ok) throw new Error("Erro ao cadastrar contato");

      alert("Contato adicionado!");
      e.target.reset();
      listarContatos();

    } catch (error) {
      console.error("❌ Erro ao adicionar:", error);
      alert("Erro ao adicionar contato");
    }
  });

  // 🔥 Inicia a listagem assim que carregar a página
  listarContatos();

  // Tornar deletarContato global (pra funcionar no botão)
  window.deletarContato = deletarContato;
});

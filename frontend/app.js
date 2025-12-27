const API = "http://localhost:8080/api/todos";

const todoListEl = document.getElementById("todoList");
const addForm = document.getElementById("addForm");
const newTitle = document.getElementById("newTitle");

async function fetchTodos() {
  const res = await fetch(API);
  const todos = await res.json();
  render(todos);
}

function render(todos) {
  todoListEl.innerHTML = "";

  todos.forEach((t) => {
    const li = document.createElement("li");

    li.innerHTML = `
      <input type="checkbox" ${t.completed ? "checked" : ""} />
      <span>${t.title}</span>
      <button class="edit">Edit</button>
      <button class="delete">Delete</button>
    `;

    // Toggle completed
    li.querySelector("input").addEventListener("change", async (e) => {
      await fetch(`${API}/${t.id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          title: t.title,
          completed: e.target.checked,
        }),
      });

      fetchTodos();
    });

    // Edit title
    li.querySelector(".edit").addEventListener("click", async () => {
      const newValue = prompt("Edit:", t.title);
      if (newValue === null) return;

      const title = newValue.trim();
      if (!title) return alert("Title is not null");

      await fetch(`${API}/${t.id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          title,
          completed: t.completed,
        }),
      });

      fetchTodos();
    });

    // Delete
    li.querySelector(".delete").addEventListener("click", async () => {
      await fetch(`${API}/${t.id}`, {
        method: "DELETE",
      });

      fetchTodos();
    });

    todoListEl.appendChild(li);
  });
}

addForm.addEventListener("submit", async (e) => {
  e.preventDefault();

  const title = newTitle.value.trim();
  if (!title) return;

  await fetch(API, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      title,
      completed: false,
    }),
  });

  newTitle.value = "";
  fetchTodos();
});

fetchTodos();

const body = document.getElementById("collection-body");
const message = document.getElementById("message");

function addCell(row, label, text) {
  const cell = document.createElement("td");
  cell.setAttribute("data-label", label);
  cell.textContent = text;
  row.appendChild(cell);
}

fetch("data/games.json")
  .then(function (response) {
    if (!response.ok) { throw new Error("HTTP " + response.status); }
    return response.json();
  })
  .then(function (games) {
    games.forEach(function (game) {
      const row = document.createElement("tr");
      addCell(row, "Title", game.title);
      addCell(row, "Genre", game.genre);
      addCell(row, "Release year", game.releaseYear);
      addCell(row, "Developer", game.developer);
      addCell(row, "Status", game.status);
      body.appendChild(row);
    });
  })
  .catch(function () {
    message.className = "error";
    message.textContent = "The collection could not be loaded. Please try again later.";
  });

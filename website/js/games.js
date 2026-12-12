const container = document.getElementById("game-cards");
const message = document.getElementById("message");

fetch("data/games.json")
  .then(function (response) {
    if (!response.ok) { throw new Error("HTTP " + response.status); }
    return response.json();
  })
  .then(function (games) {
    games.slice(0, 6) /* showcase: only six games; the Collection page lists all */.forEach(function (game) {
      const card = document.createElement("article");
      card.className = "card";

      const cover = document.createElement("div");
      cover.className = "cover";
      cover.setAttribute("aria-hidden", "true");
      cover.textContent = game.title.charAt(0);

      const title = document.createElement("h2");
      title.textContent = game.title;

      const tag = document.createElement("span");
      tag.className = "tag";
      tag.textContent = game.genre + " \u00b7 " + game.releaseYear;

      card.append(cover, title, tag);
      container.appendChild(card);
    });
  })
  .catch(function () {
    message.className = "error";
    message.textContent = "The games could not be loaded. Please try again later.";
  });

const button = document.getElementById("menu-button");
const links = document.getElementById("nav-links");

button.addEventListener("click", function () {
  const open = links.classList.toggle("open");
  button.setAttribute("aria-expanded", open);
  button.textContent = open ? "\u2715" : "\u2630";
});

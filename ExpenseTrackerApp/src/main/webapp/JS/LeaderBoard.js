

function toggleDownloadMenu() {
    const menu = document.getElementById("downloadMenu");

    if (menu.style.display === "block") {
        menu.style.display = "none";
    } else {
        menu.style.display = "block";
    }
}

// Agar user bahar click kare to menu band ho jaye
window.onclick = function(event) {

    if (!event.target.matches('.download-btn')) {

        const menu = document.getElementById("downloadMenu");

        if (menu.style.display === "block") {
            menu.style.display = "none";
        }
    }
};


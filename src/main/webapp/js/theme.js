(function () {
    const STORAGE_KEY = "personalpage-theme";

    function applyTheme(theme) {
        document.documentElement.setAttribute("data-theme", theme);
        const btn = document.getElementById("themeToggle");
        if (btn) {
            const isDark = theme === "dark";
            btn.setAttribute("aria-label", isDark ? "Cambiar a modo claro" : "Cambiar a modo oscuro");
            btn.setAttribute("title", isDark ? "Modo claro" : "Modo oscuro");
        }
    }

    document.addEventListener("DOMContentLoaded", function () {
        const current = document.documentElement.getAttribute("data-theme") || "light";
        applyTheme(current);

        const btn = document.getElementById("themeToggle");
        if (!btn) return;

        btn.addEventListener("click", function () {
            const next = document.documentElement.getAttribute("data-theme") === "dark" ? "light" : "dark";
            localStorage.setItem(STORAGE_KEY, next);
            applyTheme(next);
        });
    });
})();

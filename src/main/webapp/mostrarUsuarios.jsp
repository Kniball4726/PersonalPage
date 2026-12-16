<%@page import="java.util.List"%>
<%@page import="logica.Usuarios"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%!
    private String esc(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;");
    }
%>
<%
    List<Usuarios> listaUsuarios = (List<Usuarios>) request.getSession().getAttribute("listaUsuarios");
    int totalUsuarios = (listaUsuarios != null) ? listaUsuarios.size() : 0;
%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>PersonalPage · Lista de Usuarios</title>
        <script>
            (function () {
                var saved = localStorage.getItem("personalpage-theme");
                var prefersDark = window.matchMedia && window.matchMedia("(prefers-color-scheme: dark)").matches;
                document.documentElement.setAttribute("data-theme", saved || (prefersDark ? "dark" : "light"));
            })();
        </script>
        <link rel="stylesheet" href="css/styles.css">
    </head>
    <body>
        <header class="navbar">
            <div class="navbar-inner">
                <a href="index.jsp" class="brand">
                    <span class="brand-icon" aria-hidden="true">
                        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
                            <path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2"/>
                            <circle cx="9" cy="7" r="4"/>
                            <path d="M22 21v-2a4 4 0 0 0-3-3.87"/>
                            <path d="M16 3.13a4 4 0 0 1 0 7.75"/>
                        </svg>
                    </span>
                    <span>PersonalPage</span>
                </a>
                <nav class="nav-links">
                    <a href="index.jsp" class="nav-link">Registrar</a>
                    <a href="svUsuarios" class="nav-link active">Ver usuarios</a>
                    <button type="button" id="themeToggle" class="theme-toggle" aria-label="Cambiar tema" title="Cambiar tema">
                        <svg class="icon-moon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                            <path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/>
                        </svg>
                        <svg class="icon-sun" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                            <circle cx="12" cy="12" r="5"/>
                            <line x1="12" y1="1" x2="12" y2="3"/>
                            <line x1="12" y1="21" x2="12" y2="23"/>
                            <line x1="4.22" y1="4.22" x2="5.64" y2="5.64"/>
                            <line x1="18.36" y1="18.36" x2="19.78" y2="19.78"/>
                            <line x1="1" y1="12" x2="3" y2="12"/>
                            <line x1="21" y1="12" x2="23" y2="12"/>
                            <line x1="4.22" y1="19.78" x2="5.64" y2="18.36"/>
                            <line x1="18.36" y1="5.64" x2="19.78" y2="4.22"/>
                        </svg>
                    </button>
                </nav>
            </div>
        </header>

        <main class="container">
            <div class="page-header">
                <div>
                    <h1 class="page-title">Usuarios registrados</h1>
                    <p class="page-subtitle">
                        Listado actualizado desde la base de datos
                        <span class="badge badge-primary" style="margin-left: 0.4rem;">
                            <%= totalUsuarios %> <%= totalUsuarios == 1 ? "usuario" : "usuarios" %>
                        </span>
                    </p>
                </div>
                <div class="page-actions">
                    <a href="index.jsp" class="btn btn-secondary">
                        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                            <line x1="19" y1="12" x2="5" y2="12"/>
                            <polyline points="12 19 5 12 12 5"/>
                        </svg>
                        Volver
                    </a>
                    <a href="index.jsp" class="btn btn-primary">
                        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                            <line x1="12" y1="5" x2="12" y2="19"/>
                            <line x1="5" y1="12" x2="19" y2="12"/>
                        </svg>
                        Nuevo usuario
                    </a>
                </div>
            </div>

            <section class="card">
                <% if (listaUsuarios == null || listaUsuarios.isEmpty()) { %>
                    <div class="empty-state">
                        <div class="empty-icon" aria-hidden="true">
                            <svg width="26" height="26" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                <path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/>
                                <circle cx="9" cy="7" r="4"/>
                                <line x1="23" y1="11" x2="17" y2="11"/>
                            </svg>
                        </div>
                        <h2>Todavía no hay usuarios registrados</h2>
                        <p>Agrega el primer cliente desde el formulario para verlo listado aquí.</p>
                        <a href="index.jsp" class="btn btn-primary">Registrar primer usuario</a>
                    </div>
                <% } else { %>
                    <div class="table-wrapper">
                        <table class="users-table">
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>ID</th>
                                    <th>Nombre completo</th>
                                    <th>DNI</th>
                                    <th>Teléfono</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    int contador = 1;
                                    for (Usuarios usu : listaUsuarios) {
                                %>
                                    <tr>
                                        <td class="helper-text"><%= contador %></td>
                                        <td><span class="badge badge-neutral">#<%= usu.getId() %></span></td>
                                        <td class="user-name"><%= esc(usu.getNombre()) %> <%= esc(usu.getApellido()) %></td>
                                        <td><%= esc(usu.getDni()) %></td>
                                        <td><%= esc(usu.getTelefono()) %></td>
                                    </tr>
                                <%
                                        contador++;
                                    }
                                %>
                            </tbody>
                        </table>
                    </div>
                <% } %>
            </section>
        </main>
        <script src="js/theme.js"></script>
    </body>
</html>

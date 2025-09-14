package org.example.lab04livia;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/curso")
public class CursoServlet extends HttpServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/School";
    private static final String USER = "root";
    private static final String PASS = "";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("editar".equals(action)) {
            editar(request, response);
        } else if ("eliminar".equals(action)) {
            eliminar(request, response);
        } else {
            listar(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String credito = request.getParameter("credito");

        PrintWriter out = response.getWriter();
        response.setContentType("text/html;charset=UTF-8");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASS);

            if ("actualizar".equals(action)) {
                PreparedStatement stmt = conn.prepareStatement(
                        "UPDATE Curso SET vchCurNombre=?, intCurCreditos=? WHERE chrCurCodigo=?");
                stmt.setString(1, nombre);
                stmt.setInt(2, Integer.parseInt(credito));
                stmt.setString(3, codigo);
                stmt.executeUpdate();
                out.println("<p>Curso actualizado correctamente.</p>");
            } else {
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO Curso VALUES (?, ?, ?)");
                stmt.setString(1, codigo);
                stmt.setString(2, nombre);
                stmt.setInt(3, Integer.parseInt(credito));
                stmt.executeUpdate();
                out.println("<p>Curso agregado correctamente.</p>");
            }

            out.println("<a href='curso?action=listar'>Volver a la lista</a>");
            conn.close();

        } catch (Exception e) {
            out.println("<p>Error al procesar: " + e.getMessage() + "</p>");
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();
        response.setContentType("text/html;charset=UTF-8");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM curso");

            out.println("<html><body><h2>Lista de Cursos</h2>");
            out.println("<table border='1'>");
            out.println("<tr><th>Código</th><th>Nombre</th><th>Créditos</th><th>Acciones</th></tr>");

            while (rs.next()) {
                String codigo = rs.getString("chrCurCodigo");
                out.println("<tr>");
                out.println("<td>" + codigo + "</td>");
                out.println("<td>" + rs.getString("vchCurNombre") + "</td>");
                out.println("<td>" + rs.getInt("intCurCreditos") + "</td>");
                out.println("<td><a href='curso?action=editar&codigo=" + codigo + "'>Editar</a> | " +
                        "<a href='curso?action=eliminar&codigo=" + codigo + "'>Eliminar</a></td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("<a href='index.html'>Registrar nuevo curso</a>");
            out.println("</body></html>");

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            out.println("<p>Error al listar cursos: " + e.getMessage() + "</p>");
        }
    }

    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String codigo = request.getParameter("codigo");
        PrintWriter out = response.getWriter();
        response.setContentType("text/html;charset=UTF-8");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM Curso WHERE chrCurCodigo = ?");
            stmt.setString(1, codigo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                out.println("<html><body><h2>Editar Curso</h2>");
                out.println("<form action='curso' method='post'>");
                out.println("<input type='hidden' name='action' value='actualizar'>");
                out.println("Código: <input type='text' name='codigo' value='" + rs.getString("chrCurCodigo") + "' readonly><br>");
                out.println("Nombre: <input type='text' name='nombre' value='" + rs.getString("vchCurNombre") + "'><br>");
                out.println("Créditos: <input type='number' name='credito' value='" + rs.getInt("intCurCreditos") + "'><br>");
                out.println("<input type='submit' value='Actualizar'>");
                out.println("</form></body></html>");
            } else {
                out.println("<p>Error al eliminar el curso.</p>");
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            out.println("<p>Error al editar curso: " + e.getMessage() + "</p>");
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String codigo = request.getParameter("codigo");
        PrintWriter out = response.getWriter();
        response.setContentType("text/html;charset=UTF-8");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement stmt = conn.prepareStatement(
                    "DELETE FROM Curso WHERE chrCurCodigo = ?");
            stmt.setString(1, codigo);
            int resultado = stmt.executeUpdate();

            if (resultado > 0) {
                out.println("<p>Curso eliminado correctamente.</p>");
            } else {
                out.println("<p>Error al eliminar el curso.</p>");
            }

            out.println("<a href='curso?action=listar'>Volver a la lista</a>");

            stmt.close();
            conn.close();

        } catch (Exception e) {
            out.println("<p>Error al eliminar curso: " + e.getMessage() + "</p>");
        }
    }
}

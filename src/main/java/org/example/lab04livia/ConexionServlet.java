package org.example.lab04livia;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/conexion")
public class ConexionServlet extends HttpServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/escuela";
    private static final String USER = "root";
    private static final String PASS = "";

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try {
                Connection conn = DriverManager.getConnection(URL, USER, PASS);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM curso");

                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Lista de Cursos</title>");
                out.println("<style>");
                out.println("table { border-collapse: collapse; width: 60%; margin: 20px 0; }");
                out.println("th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }");
                out.println("th { background-color: #f2f2f2; }");
                out.println("</style>");
                out.println("</head>");
                out.println("<body>");

                out.println("<h2>Lista de Cursos:</h2>");
                out.println("<table>");
                out.println("<tr><th>ID</th><th>Nombre</th><th>Créditos</th></tr>");

                while (rs.next()) {
                    out.println("<tr>");
                    int id = rs.getInt("columnindex_1");
                    String formattedId = String.format("c%02d", id);
                    out.println("<td>" + formattedId + "</td>");
                    out.println("<td>" + rs.getString("columnindex_2") + "</td>");
                    out.println("<td>" + rs.getInt("columnindex_3") + "</td>");
                    out.println("</tr>");
                }

                out.println("</table>");
                out.println("</body>");
                out.println("</html>");

                rs.close();
                stmt.close();
                conn.close();

            } catch (SQLException e) {
                out.println("<p>Error de SQL: " + e.getMessage() + "</p>");
                e.printStackTrace(out);
            }

        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
            e.printStackTrace(out);
        }
    }
}
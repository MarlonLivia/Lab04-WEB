<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8" />
    <title>Casuística 04 — Cálculo de Bonificaciones y Descuentos</title>
    <meta name="viewport" content="width=device-width, initial-scale=1" />

    <link rel="stylesheet" href="assets/styles.css" />
</head>
<body>
<header class="app-header">
    <div class="wrapper">
        <h1>CASUÍSTICA 04</h1>
        <p>Cálculo de bonificaciones por producción y descuentos laborales</p>
    </div>
</header>

<main class="wrapper">
    <section class="card">
        <h2 class="card-title">Tabla de Bonificaciones</h2>
        <div class="table-scroll">
            <table class="table">
                <thead>
                <tr>
                    <th>CATEGORÍA</th>
                    <th>BONIFICACIÓN (S/)</th>
                </tr>
                </thead>
                <tbody>
                <tr>
                    <td><strong>Categoría A</strong></td>
                    <td>S/ 250.00</td>
                </tr>
                <tr>
                    <td><strong>Categoría B</strong></td>
                    <td>S/ 150.00</td>
                </tr>
                <tr>
                    <td><strong>Categoría C</strong></td>
                    <td>S/ 100.00</td>
                </tr>
                <tr>
                    <td><strong>Categoría D</strong></td>
                    <td>S/ 50.00</td>
                </tr>
                </tbody>
            </table>
        </div>

        <div class="mt">
            <h3>Información adicional:</h3>
            <ul style="list-style-type: disc; margin-left: 20px;">
                <li><strong>Condición:</strong> Bonificación aplicable solo si se confeccionan más de 700 unidades</li>
                <li><strong>Descuentos:</strong> Impuestos 9%, Seguro 2%, Solidaridad 1%</li>
                <li><strong>Límite descuento seguro:</strong> Máximo S/ 20.00</li>
            </ul>
        </div>
    </section>

    <section class="grid-2 gap card">
        <div>
            <h2 class="card-title">Calculadora de Ingresos</h2>
            <form method="post" action="" class="form">
                <div class="form-group">
                    <label for="nombre">Nombre del obrero</label>
                    <input type="text" id="nombre" name="nombre" placeholder="Ej. Carlos López" required />
                </div>

                <div class="form-group">
                    <label for="categoria">Categoría del obrero</label>
                    <select id="categoria" name="categoria" required>
                        <option value="">Seleccione la categoría</option>
                        <option value="A">Categoría A</option>
                        <option value="B">Categoría B</option>
                        <option value="C">Categoría C</option>
                        <option value="D">Categoría D</option>
                    </select>
                </div>

                <div class="form-group">
                    <label for="unidades">Unidades confeccionadas</label>
                    <input type="number" id="unidades" name="unidades" placeholder="Ej. 750" min="0" required />
                </div>

                <div class="form-group">
                    <label for="sueldo">Sueldo base (S/)</label>
                    <input type="number" id="sueldo" name="sueldo" placeholder="Ej. 1200.00" min="0" step="0.01" required />
                </div>

                <div class="actions">
                    <button type="submit" class="btn">Calcular ingresos</button>
                    <button type="reset" class="btn btn-secondary">Limpiar</button>
                </div>
            </form>
        </div>

        <div>
            <%
                if ("POST".equalsIgnoreCase(request.getMethod())) {
                    try {
                        String nombre = request.getParameter("nombre");
                        String categoria = request.getParameter("categoria");
                        String unidadesStr = request.getParameter("unidades");
                        String sueldoStr = request.getParameter("sueldo");

                        if (nombre != null && categoria != null && unidadesStr != null && sueldoStr != null &&
                                !unidadesStr.trim().isEmpty() && !sueldoStr.trim().isEmpty()) {

                            int unidades = Integer.parseInt(unidadesStr);
                            double sueldoBase = Double.parseDouble(sueldoStr);
                            double bonificacion = 0.0;

                            if (unidades > 700) {
                                switch (categoria) {
                                    case "A": bonificacion = 250.0; break;
                                    case "B": bonificacion = 150.0; break;
                                    case "C": bonificacion = 100.0; break;
                                    case "D": bonificacion = 50.0; break;
                                }
                            }


                            double ingresosTotales = sueldoBase + bonificacion;
                            double descuentoImpuestos = ingresosTotales * 0.09;
                            double descuentoSeguro = Math.min(ingresosTotales * 0.02, 20.0);
                            double descuentoSolidaridad = ingresosTotales * 0.01;
                            double totalDescuentos = descuentoImpuestos + descuentoSeguro + descuentoSolidaridad;
                            double sueldoNeto = ingresosTotales - totalDescuentos;
                            boolean aplicaBonificacion = unidades > 700;
            %>
            <aside class="result card success">
                <h2 class="card-title">Resultado del cálculo</h2>
                <div class="pill">
                    <strong>Obrero:</strong> <%= nombre %> &nbsp;|&nbsp;
                    <strong>Categoría:</strong> <%= categoria %> &nbsp;|&nbsp;
                    <strong>Unidades:</strong> <%= unidades %>
                </div>

                <ul class="summary">
                    <li><span>Sueldo base</span><strong>S/ <%= String.format("%.2f", sueldoBase) %></strong></li>
                    <li><span>Bonificación <%= aplicaBonificacion ? "(aplicada)" : "(no aplicada)" %></span>
                        <strong>S/ <%= String.format("%.2f", bonificacion) %></strong></li>
                    <li><span>Ingresos totales</span><strong>S/ <%= String.format("%.2f", ingresosTotales) %></strong></li>
                    <li style="border-top: 1px solid #eee; margin-top: 10px; padding-top: 10px;">
                        <span>Descuento impuestos (9%)</span><strong>S/ <%= String.format("%.2f", descuentoImpuestos) %></strong>
                    </li>
                    <li><span>Descuento seguro (2%, máx. S/ 20)</span><strong>S/ <%= String.format("%.2f", descuentoSeguro) %></strong></li>
                    <li><span>Descuento solidaridad (1%)</span><strong>S/ <%= String.format("%.2f", descuentoSolidaridad) %></strong></li>
                    <li><span>Total descuentos</span><strong>S/ <%= String.format("%.2f", totalDescuentos) %></strong></li>
                    <li class="total"><span>Sueldo neto a recibir</span><strong>S/ <%= String.format("%.2f", sueldoNeto) %></strong></li>
                </ul>

                <% if (!aplicaBonificacion) { %>
                <div style="margin-top: 15px; padding: 10px; background-color: #fff3cd; border-left: 4px solid #ffc107; border-radius: 4px;">
                    <small><strong>Nota:</strong> No se aplicó bonificación porque las unidades confeccionadas (<%= unidades %>) no superan las 700 unidades requeridas.</small>
                </div>
                <% } %>
            </aside>
            <%
                }
            } catch (NumberFormatException e) {
            %>
            <aside class="result card error">
                <h2 class="card-title">Error en el cálculo</h2>
                <p>Por favor, ingrese valores numéricos válidos para las unidades y el sueldo.</p>
            </aside>
            <%
                    }
                }
            %>
        </div>
    </section>

    <nav class="center mt">
        <a class="link" href="index.jsp">Inicio</a>
    </nav>

</main>

<footer class="app-footer">
    <div class="wrapper">
        <small>© <%= new java.util.GregorianCalendar().get(java.util.Calendar.YEAR) %> — Cálculo de Bonificaciones y Descuentos</small>
    </div>
</footer>
</body>
</html>
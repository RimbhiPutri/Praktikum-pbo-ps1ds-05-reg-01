<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Daftar Eksperimen</title>
        <style>
            table { border-collapse: collapse; width: 100%; }
            th, td { border: 1px solid black; padding: 8px; text-align: left; }
            th { background-color: #f2f2f2; }
            .stat-box { padding: 10px; background-color: #e6f7ff; border: 1px solid #91d5ff; margin-bottom: 20px; }
        </style>
    </head>
    <body>
        <h2>Daftar Eksperimen Model</h2>
        
        <div class="stat-box">
            <h3>Ringkasan Statistik (SQL Query)</h3>
            <%
                JDBC dbStat = new JDBC();
                if (dbStat.isConnected) {
                    ResultSet rsStat = dbStat.getData("select count(*) as total, avg(akurasi) as rata2, max(akurasi) as tertinggi from eksperimen");
                    if (rsStat != null && rsStat.next()) {
                        out.print("<p>Total Eksperimen: <b>" + rsStat.getInt("total") + "</b></p>");
                        out.print("<p>Rata-rata Akurasi: <b>" + String.format("%.2f", rsStat.getDouble("rata2")) + "%</b></p>");
                        out.print("<p>Akurasi Tertinggi: <b>" + String.format("%.2f", rsStat.getDouble("tertinggi")) + "%</b></p>");
                    }
                    dbStat.disconnect();
                }
            %>
        </div>

        <p><a href="tambaheksperimen.jsp">+ Tambah Eksperimen Baru</a></p>

        <table>
            <tr>
                <th>ID</th>
                <th>Nama Model</th>
                <th>Algoritma</th>
                <th>Akurasi (%)</th>
                <th>Status</th>
                <th>Aksi</th>
            </tr>
            <%
                JDBC db = new JDBC();
                if (db.isConnected) {
                    ResultSet rs = db.getData("select * from eksperimen");
                    while (rs != null && rs.next()) {
                        int id = rs.getInt("id");
                        double akurasi = rs.getDouble("akurasi");
                        String status = (akurasi >= 80) ? "Baik" : "Perlu Ditingkatkan";
                        
                        out.print("<tr>");
                        out.print("<td>" + id + "</td>");
                        out.print("<td>" + rs.getString("nama_model") + "</td>");
                        out.print("<td>" + rs.getString("algoritma") + "</td>");
                        out.print("<td>" + akurasi + "</td>");
                        out.print("<td>" + status + "</td>");
                        out.print("<td><a href='editeksperimen.jsp?id=" + id + "'>Update</a></td>");
                        out.print("</tr>");
                    }
                    db.disconnect();
                } else {
                    out.print("<tr><td colspan='6'>" + db.message + "</td></tr>");
                }
            %>
        </table>
    </body>
</html>
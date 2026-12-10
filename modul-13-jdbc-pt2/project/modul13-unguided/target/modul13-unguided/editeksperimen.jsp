<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Eksperimen</title>
    </head>
    <body>
        <h2>Form Edit Eksperimen</h2>
        <% if (request.getParameter("error") != null) { %>
            <p style="color:red;">Akurasi harus berupa angka antara 0 sampai 100!</p>
        <% } %>
        <%
            String id = request.getParameter("id");
            String nama_model = "";
            String algoritma = "";
            String akurasi = "";
            
            JDBC db = new JDBC();
            if (db.isConnected) {
                ResultSet rs = db.getData("select * from eksperimen where id = '" + id + "'");
                if (rs != null && rs.next()) {
                    nama_model = rs.getString("nama_model");
                    algoritma = rs.getString("algoritma");
                    akurasi = rs.getString("akurasi");
                }
                db.disconnect();
            }
        %>
        <form method="post" action="EksperimenServlet?m=upd&id=<%=id%>">
            Nama Model: <input type="text" name="nama_model" value="<%=nama_model%>" required /><br /><br />
            Algoritma: <input type="text" name="algoritma" value="<%=algoritma%>" required /><br /><br />
            Akurasi (%): <input type="number" step="0.1" name="akurasi" value="<%=akurasi%>" required /><br /><br />
            <input type="submit" value="Edit" />
        </form>
        <br />
        <a href="daftareksperimen.jsp">&larr; Kembali ke Daftar</a>
    </body>
</html>
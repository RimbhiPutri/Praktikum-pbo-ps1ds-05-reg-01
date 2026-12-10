<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Tambah Eksperimen</title>
    </head>
    <body>
        <h2>Form Tambah Eksperimen</h2>
        <% if (request.getParameter("error") != null) { %>
            <p style="color:red;">Akurasi harus berupa angka antara 0 sampai 100!</p>
        <% } %>
        <form method="post" action="EksperimenServlet">
            Nama Model: <input type="text" name="nama_model" required /><br /><br />
            Algoritma: <input type="text" name="algoritma" required /><br /><br />
            Akurasi (%): <input type="number" step="0.1" name="akurasi" required /><br /><br />
            <input type="submit" value="Tambah" />
        </form>
        <br />
        <a href="daftareksperimen.jsp">&larr; Kembali ke Daftar</a>
    </body>
</html>
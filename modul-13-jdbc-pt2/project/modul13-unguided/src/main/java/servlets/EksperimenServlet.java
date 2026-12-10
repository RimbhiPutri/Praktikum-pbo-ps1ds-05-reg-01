package main.java.servlets;

import classes.JDBC;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EksperimenServlet", urlPatterns = {"/EksperimenServlet"})
public class EksperimenServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String menu = request.getParameter("m");
        String namaModel = request.getParameter("nama_model");
        String algoritma = request.getParameter("algoritma");
        String akurasiStr = request.getParameter("akurasi");

        // Validasi Akurasi (0 - 100)
        double akurasi = 0;
        boolean valid = true;
        try {
            akurasi = Double.parseDouble(akurasiStr);
            if (akurasi < 0 || akurasi > 100) {
                valid = false;
            }
        } catch (NumberFormatException e) {
            valid = false;
        }

        if (valid) {
            JDBC db = new JDBC();
            if (db.isConnected) {
                if ("upd".equals(menu)) {
                    String id = request.getParameter("id");
                    db.runQuery("update eksperimen set nama_model='" + namaModel + "', algoritma='" + algoritma + "', akurasi=" + akurasi + " where id='" + id + "'");
                } else {
                    db.runQuery("insert into eksperimen (nama_model, algoritma, akurasi) values ('" + namaModel + "', '" + algoritma + "', " + akurasi + ")");
                }
                db.disconnect();
            }
            // Jika sukses, kembali ke daftar
            response.sendRedirect("daftareksperimen.jsp");
        } else {
            // Jika tidak valid, kembalikan ke form (dengan pesan error sederhana di URL)
            if ("upd".equals(menu)) {
                response.sendRedirect("editeksperimen.jsp?id=" + request.getParameter("id") + "&error=invalid");
            } else {
                response.sendRedirect("tambaheksperimen.jsp?error=invalid");
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}


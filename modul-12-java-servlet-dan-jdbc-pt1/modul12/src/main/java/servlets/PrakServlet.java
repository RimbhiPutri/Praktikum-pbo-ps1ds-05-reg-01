package main.java.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PrakServlet", urlPatterns = {"/PrakServlet"})
public class PrakServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // Mengambil data dari form index.jsp
        String nim = request.getParameter("nim");
        String nama = request.getParameter("nama");

        // Memformat teks
        nim = "NIM Anda adalah: " + nim;
        nama = "Nama Anda adalah: " + nama;

        // Menyimpan data ke request
        request.setAttribute("nim", nim);
        request.setAttribute("nama", nama);

        // Kembali ke index.jsp
        request.getRequestDispatcher("index.jsp").forward(request, response);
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
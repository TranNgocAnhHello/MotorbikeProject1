/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dal.MotorbikeDAO;
import models.Account;
import models.Motorbike;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.PrintWriter;

// Annotation này k đc xoá
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 1024 * 1024 * 5, maxRequestSize = 1024 * 1024 * 5 * 5)
@WebServlet(name = "MotorbikeInsertController", urlPatterns = {"/MotorbikeInsertController"})
public class MotorbikeInsertController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MotorbikeInsertController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MotorbikeInsertController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // processRequest(request, response);
        try {
            String type = request.getParameter("type");
            String brand = request.getParameter("brand");
            String description = request.getParameter("description");
            String plateNumber = request.getParameter("plateNumber");
            int modelYear = Integer.parseInt(request.getParameter("modelYear"));
            int price = Integer.parseInt(request.getParameter("pricePerDay"));
            Part filePart = request.getPart("imageFile");
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String uploadPath = getServletContext().getRealPath("") + File.separator + "image";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdir(); // Tự động tạo thư mục image nếu chưa có
            }
            String dbImagePath = ""; // Biến để lưu đường dẫn vào Database

            // Nếu có 
            if (fileName != null && !fileName.isEmpty()) {

                filePart.write(uploadPath + File.separator + fileName);
                //  "image/ten_anh.jpg"
                dbImagePath = "image/" + fileName;
            }
            MotorbikeDAO dao = new MotorbikeDAO();
            dao.InsertMotorbike(type, brand, description, modelYear, price, dbImagePath, plateNumber);
            List<Motorbike> motorbikes = dao.GetMotorbikes();
            request.setAttribute("motorbikes", motorbikes);
            HttpSession session = request.getSession();
            Account user = (Account) session.getAttribute("user");
            if (user != null) {
                request.setAttribute("username", user.getUsername());
            }
            request.getRequestDispatcher("views/Admin.jsp").forward(request, response);

        } catch (Exception e) {
            System.out.println("Lỗi ở MotorbikeInsertController: " + e.getMessage());

        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dal.CustomerDAO;
import dal.MotorbikeDAO;
import dal.RentalDAO;
import dal.RentalDetailDAO;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import models.Account;
import models.Rental;

/**
 *
 * @author PV
 */
public class MotorbikeBookingController extends HttpServlet {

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
            out.println("<title>Servlet MotorbikeBookingController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MotorbikeBookingController at " + request.getContextPath() + "</h1>");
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
        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("Login");
            return;
        }
        RentalDAO rdao = new RentalDAO();
        if (user.roleID == 1) {
            String id = request.getParameter("id");
            String mod = request.getParameter("mod");
            if (id != null && mod != null) {
                int rentalID = Integer.parseInt(id);
                if (mod.equals("1")) {
                    rdao.UpdateRental(rentalID, "APPROVED");
                } else {
                    rdao.UpdateRental(rentalID, "REJECTED");
                }
            }
            List<Rental> rentals = rdao.GetRentals();
            request.setAttribute("rentals", rentals);
            request.setAttribute("roleID", user.roleID);
            RequestDispatcher rd = request.getRequestDispatcher("views/MyBookings.jsp");
            rd.forward(request, response);
        } else {
            request.setAttribute("roleID", user.roleID);
            RequestDispatcher rd = request.getRequestDispatcher("views/Booking.jsp");
            rd.forward(request, response);
        }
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
        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("Login");
            return;
        }
        CustomerDAO cusdao = new CustomerDAO();
        int customerID = cusdao.GetCustomerIDByAccountID(user.accountID);
        RentalDAO rdao = new RentalDAO();
        String startTime = request.getParameter("startTime");
        String endTime = request.getParameter("endTime");
        if (rdao.checkValidDate(startTime, endTime) == true) {
            String errorDate = "Invalid date";
            request.setAttribute("errorDate", errorDate);
        } else {
            int rentalID = rdao.InsertRental(customerID, startTime, endTime);
            MotorbikeDAO mdao = new MotorbikeDAO();
            RentalDetailDAO rddao = new RentalDetailDAO();
            String[] motorbikeIDs = request.getParameterValues("motorbikeID");
            if (motorbikeIDs != null && motorbikeIDs.length > 0) {
                for (String id : motorbikeIDs) {
                    int motorbikeID = Integer.parseInt(id);
                    int pricePerDay = mdao.GetMotorbikePriceByID(motorbikeID);
                    int totalDay = Integer.parseInt(endTime.substring(8, 10)) - Integer.parseInt(startTime.substring(8, 10));
                    int totalAmount = totalDay * pricePerDay;
                    rddao.InsertRentalDetail(rentalID, motorbikeID, totalDay, pricePerDay, totalAmount);
                }
                session.setAttribute("bookingSuccess", "Booking Successfully!");
            } else {
                session.setAttribute("bookingSuccess", "Please choose at least one motorbike!");
            }
        }
        response.sendRedirect("MotorbikeBooking");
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

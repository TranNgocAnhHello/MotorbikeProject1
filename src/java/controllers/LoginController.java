package controllers;

import jakarta.servlet.annotation.WebServlet;
import dal.AccountDAO;
import dal.CustomerDAO;
import dal.MotorbikeDAO;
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
import models.Motorbike;

@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LoginController</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LoginController at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account user = (Account)session.getAttribute("user");
        if (user == null) {
            RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
            rd.forward(request, response);
        } else {
            request.setAttribute("user", user.accountID);
            request.setAttribute("roleID", user.roleID);
            RequestDispatcher rd = request.getRequestDispatcher(user.roleID == 1 ? "views/Admin.jsp" : "views/Customer.jsp");
            rd.forward(request, response);
        }
    } 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        AccountDAO dao = new AccountDAO();
        Account account = dao.GetAccountById(username);
        
        if (account != null 
                && username.equals(account.username) 
                && password.equals(account.password)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", account);
            session.setAttribute("roleID", account.roleID);
            request.setAttribute("username", username);
            MotorbikeDAO mdao = new MotorbikeDAO();
            List<Motorbike> motorbikes = mdao.GetMotorbikes();
            request.setAttribute("motorbikes", motorbikes);
            if(account.roleID == 1) {
                RequestDispatcher rd = request.getRequestDispatcher("views/Admin.jsp");
                rd.forward(request, response);
            }
            else {
                CustomerDAO cdao = new CustomerDAO();
                int customerID = cdao.GetCustomerIDByAccountID(account.accountID);
                session.setAttribute("customerID", customerID);
                RequestDispatcher rd = request.getRequestDispatcher("views/Customer.jsp");
                rd.forward(request, response);
            }
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
            request.setAttribute("username", username);
            request.setAttribute("password", password);
            request.setAttribute("error", "Username and password are not valid!");
            rd.forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
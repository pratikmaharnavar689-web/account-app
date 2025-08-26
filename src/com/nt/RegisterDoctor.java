package com.nt;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class RegisterDoctor extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String specialization = req.getParameter("specialization");
        
        DoctorDAO dao = new DoctorDAO();
        int registered= dao.registerDoctor(name,email,password,specialization);
        

        if (registered>0) {
            RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
            rd.forward(req, res);
            
        } else {
        	 RequestDispatcher rd = req.getRequestDispatcher("registerDoctor.jsp");
             rd.forward(req, res);
        }
    }
}

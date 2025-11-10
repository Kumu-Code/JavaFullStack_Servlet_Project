package controller;

import jakarta.servlet.RequestDispatcher;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import dao.UserDao;

/**
 * implementation class LoginServlets
 */
@WebServlet("/LoginServlets")
public class LoginServlets extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		//response.getWriter().append("Served at:").append(request.getContextPath());
		response.setContentType("text/html");
		
		PrintWriter pr=response.getWriter();
		
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		String AdminMail="Admin@gmail.com";
		String AdPwd="Admin";
		
		UserDao dao=new UserDao();
		try {
			if(dao.validateLogin(email, password)) {
				RequestDispatcher rd=request.getRequestDispatcher("home.jsp");
				rd.forward(request,response);
				
			}
			else if(email.equals(AdminMail) && password.equals(AdPwd)) {
				request.setAttribute("message","Admin login successful");
				RequestDispatcher rd=request.getRequestDispatcher("admin.jsp");
				rd.forward(request,response);
			}
			else {
				request.setAttribute("errorMessage","Invalid email or password");
				RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
				rd.include(request,response);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

}

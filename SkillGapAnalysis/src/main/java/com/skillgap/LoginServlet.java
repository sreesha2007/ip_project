package com.skillgap;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")

public class LoginServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

String username = request.getParameter("username");
String password = request.getParameter("password");

if(username.equals("admin") && password.equals("1234")){

HttpSession session = request.getSession();
session.setAttribute("user", username);

response.sendRedirect("home.html");

}
else{

response.getWriter().println("<h3>Invalid Login</h3>");

}

}

}
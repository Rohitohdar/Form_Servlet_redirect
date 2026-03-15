package com.form;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class FirstForm extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      String name=req.getParameter("user_name");
      String email=req.getParameter("user_mail");
      String Password = req.getParameter("user_pass");
      String course = req.getParameter("Course");

      resp.setContentType("text/html");
      PrintWriter out = resp.getWriter();
        out.print("<h1>Name: "+ name + "</h1>");
        out.print("<h1>Email: "+ email + "</h1>");
        out.print("<h1>Password: "+ Password + "</h1>");
        out.print("<h1>Course: "+ course + "</h1>");
    }
}


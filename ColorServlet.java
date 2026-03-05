package com.text;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ColorServlet extends HttpServlet
{
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String color = request.getParameter("color");

        Cookie c = new Cookie("favoriteColor", color);
        response.addCookie(c);

        response.sendRedirect("DisplayColorServlet");
    }
}

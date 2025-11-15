package org.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
        System.out.println("In Service");
        res.setContentType("text/html");

        PrintWriter out=res.getWriter();

        out.println("<h4><b>Hello World Ritesh</h4></b>");


        //res.getWriter().println("Hello World");
    }


}
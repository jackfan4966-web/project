package org.example.springdata.config;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @Author：方德松
 * @Package：org.example.springdata.config
 * @Project：Springdata
 * @name：Myservlet
 * @Date：2024/12/14 20:04
 * @Filename：Myservlet
 */
@WebServlet("/annotationServlet")
public class MyServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
}

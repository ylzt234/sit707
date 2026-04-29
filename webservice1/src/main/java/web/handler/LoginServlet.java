package web.handler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import web.service.LoginService;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get form parameters
        String username = request.getParameter("username");
        String password = request.getParameter("passwd");
        String dob = request.getParameter("dob");

        // Call login service
        boolean loginSuccess = LoginService.login(username, password, dob);

        // Generate response with title for Selenium
        String pageTitle = loginSuccess ? "success" : "fail";
        String htmlResponse = "<html><head><title>" + pageTitle + "</title></head>" +
                              "<body><h1>" + (loginSuccess ? "Login Successful!" : "Login Failed!") + "</h1></body></html>";

        out.println(htmlResponse);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect GET to login page or handle as needed
        response.sendRedirect("/login.html");
    }
}
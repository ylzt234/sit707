package web;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;

import web.handler.LoginServlet;
import web.handler.RegistrationServlet;
import web.handler.WelcomeServlet;

/**
 * HTTP server. Starts server and registers Java Servlets to URL routes.
 */
public class MyServer {

    private static int PORT = 8083;

    public void start() throws Exception {
        // HTTP server listening on port 8082.
        Server server = new Server(PORT);

        // URL routing/mapping handler
        ServletContextHandler handler = new ServletContextHandler(server, "/");

        // Register / URL path to end-point WelcomeServlet.
        handler.addServlet(new ServletHolder(new WelcomeServlet()), "/");

        // Register /login URL path to end-point LoginServlet.
        handler.addServlet(new ServletHolder(new LoginServlet()), "/login");

        // Register /reg URL path to end-point RegistrationServlet.
        handler.addServlet(new ServletHolder(new RegistrationServlet()), "/reg");

        server.start();
        System.out.println("Server started at http://127.0.0.1:" + PORT);
        server.join();
    }

    public static void main(String[] args) throws Exception {
        new MyServer().start();
    }
}
package com.sunrisedental.server;

import com.sun.net.httpserver.HttpServer;
import com.sunrisedental.controller.PatientController;
import com.sunrisedental.controller.DentistController;
import com.sunrisedental.controller.TreatmentController;
import com.sunrisedental.controller.AppointmentController;
import com.sunrisedental.controller.BillController;
import com.sunrisedental.controller.UserController;
import com.sunrisedental.controller.AuthController;
import com.sunrisedental.controller.DashboardController;
import com.sunrisedental.controller.ReportController;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class DentalClinicServer {

    private static final int DEFAULT_PORT = 8080;

    private DentalClinicServer() {
        
    }

    public static void main(String[] args) {

        int port = getPort();

        try {
            
            HttpServer server = HttpServer.create(
                    new InetSocketAddress("0.0.0.0", port), 0);

            AuthController authController = new AuthController();

            server.createContext("/api/auth/login", authController);

            server.createContext("/api/patients", new PatientController());
            server.createContext("/api/dentists", new DentistController());
            server.createContext("/api/treatments", new TreatmentController());
            server.createContext("/api/appointments", new AppointmentController());
            server.createContext("/api/bills", new BillController());
            server.createContext("/api/login", new UserController());
            server.createContext("/api/dashboard", new DashboardController());
            server.createContext("/api/reports", new ReportController());

            server.createContext("/health", exchange -> {
                byte[] response = "{\"status\":\"ok\"}"
                        .getBytes(StandardCharsets.UTF_8);

                exchange.getResponseHeaders().set(
                        "Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(200, response.length);
                exchange.getResponseBody().write(response);
                exchange.close();
            });

            server.createContext("/", exchange -> {
                byte[] response =
                        "Sunrise Dental Clinic Backend is running!"
                                .getBytes(StandardCharsets.UTF_8);

                exchange.getResponseHeaders().set(
                        "Content-Type", "text/plain; charset=UTF-8");
                exchange.sendResponseHeaders(200, response.length);
                exchange.getResponseBody().write(response);
                exchange.close();
            });

            server.setExecutor(null);
            server.start();

            System.out.println(
                    "Sunrise Dental Clinic Backend started successfully!");
            System.out.println("Listening on 0.0.0.0:" + port);
            System.out.println("Health check: /health");

        } catch (IOException e) {
            System.err.println("Failed to start the server.");
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static int getPort() {
        String configuredPort = System.getenv("PORT");

        if (configuredPort == null || configuredPort.isBlank()) {
            return DEFAULT_PORT;
        }

        try {
            return Integer.parseInt(configuredPort);
        } catch (NumberFormatException exception) {
            System.err.println(
                    "Invalid PORT value. Falling back to " + DEFAULT_PORT);
            return DEFAULT_PORT;
        }
    }
}

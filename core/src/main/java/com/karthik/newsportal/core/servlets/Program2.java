package com.karthik.newsportal.core.servlets;

import java.io.IOException;
import java.security.SecureRandom;

import javax.servlet.Servlet;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;

@Component(service = Servlet.class, property = {
        "sling.servlet.paths=/bin/newsportal/servlet/randomWord",
})


public class Program2 extends SlingSafeMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String sessionParam = request.getParameter("word");
        String randomParam = request.getParameter("number");
        String randomixed = request.getParameter("mixed");

        String randomWord = null;
        String randomNumber = null;
        String mixed = null;
        if (sessionParam != null) {
            randomWord = generateRandomWord();
        } else if (randomParam != null) {
            randomNumber = generateRandomNumber();
        } else if (randomixed != null) {
            mixed = generateRandomMixed();
        }

        if (randomWord != null) {
            response.getWriter().write("{\"randomWord\": \"" + randomWord + "\"}");
        } else if (randomNumber != null) {
            response.getWriter().write("{\"randomWord\": \"" + randomNumber + "\"}");
        } else if (mixed != null) {
            response.getWriter().write("{\"randomWord\": \"" + mixed + "\"}");
        } else {
            response.getWriter().write("{\"error\": \"Invalid parameter. Use 'session' or 'random'.\"}");
        }
    }

    private String generateRandomWord() {
        final String alphabet = "abcdefghijklmnopqrstuvwxyz";
        SecureRandom random = new SecureRandom();
        StringBuilder randomWord = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            int index = random.nextInt(alphabet.length());
            randomWord.append(alphabet.charAt(index));
        }

        return randomWord.toString();
    }

    private String generateRandomNumber() {
        final String alphabet = "1234567890";
        SecureRandom random = new SecureRandom();
        StringBuilder randomWord1 = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            int index = random.nextInt(alphabet.length());
            randomWord1.append(alphabet.charAt(index));
        }

        return randomWord1.toString();
    }

    private String generateRandomMixed() {
        final String alphabet1 = "abcdefghijklmnopqrstuvwxyz";
        final String alphabet = "1234567890";
        SecureRandom random = new SecureRandom();
        StringBuilder randomWord2 = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            int index = random.nextInt(alphabet1.length());
            randomWord2.append(alphabet1.charAt(index));
        }

        for (int i = 0; i < 3; i++) {
            int index = random.nextInt(alphabet.length());
            randomWord2.append(alphabet.charAt(index));
        }

        return randomWord2.toString();
    }
}

// http://localhost:4502/bin/newsportal/servlet/randomWord?word=true

// ----  path for the output for the prgm ----


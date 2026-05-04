package com.example.listener;

import javax.servlet.http.*;
import javax.servlet.annotation.WebListener;

@WebListener
public class SessionListener implements HttpSessionListener {

    private static int activeUsers = 0;

    public void sessionCreated(HttpSessionEvent se) {
        activeUsers++;
        System.out.println("Active Users: " + activeUsers);
    }

    public void sessionDestroyed(HttpSessionEvent se) {
        activeUsers--;
        System.out.println("Active Users: " + activeUsers);
    }
}

package com.example.springmodels.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@Component
public class SessionTimeoutInterceptor implements HandlerInterceptor {

    private static final long IDLE_TIMEOUT = 3 * 60 * 1000;
    private static final String LAST_ACTIVITY_TIME = "lastActivityTime";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            long currentTime = System.currentTimeMillis();
            Long lastActivityTime = (Long) session.getAttribute(LAST_ACTIVITY_TIME);
            
            if (lastActivityTime != null) {
                long idleTime = currentTime - lastActivityTime;
                
                if (idleTime > IDLE_TIMEOUT) {
                    session.invalidate();
                    response.sendRedirect("/login?timeout");
                    return false;
                }
            }
            
            session.setAttribute(LAST_ACTIVITY_TIME, currentTime);
        }
        
        return true;
    }
}


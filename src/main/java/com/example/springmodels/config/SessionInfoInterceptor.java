package com.example.springmodels.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@Component
public class SessionInfoInterceptor implements HandlerInterceptor {

    private static final String SESSION_START_TIME = "sessionStartTime";
    private static final long MAX_SESSION_DURATION = 15 * 60 * 1000;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            if (session.getAttribute(SESSION_START_TIME) == null) {
                session.setAttribute(SESSION_START_TIME, System.currentTimeMillis());
            }
            
            Long sessionStartTime = (Long) session.getAttribute(SESSION_START_TIME);
            long currentTime = System.currentTimeMillis();
            long sessionDuration = currentTime - sessionStartTime;
            
            if (sessionDuration > MAX_SESSION_DURATION) {
                session.invalidate();
                response.sendRedirect("/login?expired");
                return false;
            }
            
            long remainingTime = MAX_SESSION_DURATION - sessionDuration;
            request.setAttribute("sessionRemainingMinutes", remainingTime / (60 * 1000));
            request.setAttribute("sessionRemainingSeconds", (remainingTime % (60 * 1000)) / 1000);
        }
        
        return true;
    }
}

package com.example.profile;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ViewProfilesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String searchQuery = request.getParameter("q");
        List<ProfileBean> profiles;
        int totalProfiles = 0;
        
        try {
            ProfileDAO dao = new ProfileDAO();
            
            if (searchQuery != null && !searchQuery.trim().isEmpty()) {
                profiles = dao.search(searchQuery);
            } else {
                profiles = dao.findAll();
            }
            
            totalProfiles = profiles.size();
            
            request.setAttribute("profiles", profiles);
            request.setAttribute("totalProfiles", totalProfiles);
            request.setAttribute("searchQuery", searchQuery);
            
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading profiles: " + e.getMessage());
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        if ("resetAll".equals(action)) {
            try {
                ProfileDAO dao = new ProfileDAO();
                
                dao.deleteAll();
                
                request.setAttribute("success", 
                    "<span style='color: #28a745; font-weight: bold;'>✓ All profiles have been reset successfully!</span>");
                
                // Get empty profile list after reset
                List<ProfileBean> emptyList = dao.findAll();
                request.setAttribute("profiles", emptyList);
                request.setAttribute("totalProfiles", 0);
                request.setAttribute("searchQuery", "");
                
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
                
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", 
                    "<span style='color: #dc3545; font-weight: bold;'>Error resetting data: " + e.getMessage() + "</span>");
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            }
        } else {
            doGet(request, response);
        }
    }
}
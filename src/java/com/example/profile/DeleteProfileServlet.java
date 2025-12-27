package com.example.profile;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet(name = "DeleteProfileServlet", urlPatterns = {"/DeleteProfileServlet"})
public class DeleteProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            String idParam = request.getParameter("id");
            
            if (idParam == null || idParam.trim().isEmpty()) {
                request.setAttribute("error", "Invalid profile ID.");
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
                return;
            }
            
            int id = Integer.parseInt(idParam);
            ProfileDAO dao = new ProfileDAO();
            
            ProfileBean profile = dao.findById(id);
            
            if (profile == null) {
                request.setAttribute("error", "Profile not found.");
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
                return;
            }
            
            dao.delete(id);
            
            request.setAttribute("success", 
                "<span style='color: #28a745; font-weight: bold;'>✓ Profile for <strong>" + 
                profile.getName() + "</strong> (ID: " + profile.getStudentId() + 
                ") has been deleted successfully.</span>");
            
            ProfileDAO updatedDao = new ProfileDAO();
            List<ProfileBean> profiles = updatedDao.findAll();
            request.setAttribute("profiles", profiles);
            request.setAttribute("totalProfiles", profiles.size());

            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid profile ID format.");
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error deleting profile: " + e.getMessage());
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        }
    }
}
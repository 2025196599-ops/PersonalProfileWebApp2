package com.example.profile;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet(name = "EditProfileServlet", urlPatterns = {"/EditProfileServlet"})
public class EditProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            String idParam = request.getParameter("id");
            
            if (idParam == null || idParam.trim().isEmpty()) {
                response.sendRedirect("ViewProfilesServlet");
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
            
            // Forward to edit form
            request.setAttribute("profile", profile);
            request.getRequestDispatcher("editProfile.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading profile for editing: " + e.getMessage());
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Get form parameters
            String idParam = request.getParameter("id");
            String studentId = request.getParameter("studentId");
            String name = request.getParameter("name");
            String program = request.getParameter("program");
            String email = request.getParameter("email");
            String hobbies = request.getParameter("hobbies");
            String intro = request.getParameter("intro");
            
            if (idParam == null || idParam.trim().isEmpty()) {
                request.setAttribute("error", "Invalid profile ID.");
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
                return;
            }
            
            int id = Integer.parseInt(idParam);
            
            // Validate required fields
            if (studentId == null || studentId.trim().isEmpty() ||
                name == null || name.trim().isEmpty() ||
                program == null || program.trim().isEmpty() ||
                email == null || email.trim().isEmpty()) {
                
                request.setAttribute("error", 
                    "<span style='color: #dc3545; font-weight: bold;'>⚠️ Please fill in all required fields.</span>");
                
                ProfileBean tempProfile = new ProfileBean();
                tempProfile.setId(id);
                tempProfile.setStudentId(studentId != null ? studentId : "");
                tempProfile.setName(name != null ? name : "");
                tempProfile.setProgram(program != null ? program : "");
                tempProfile.setEmail(email != null ? email : "");
                tempProfile.setHobbies(hobbies != null ? hobbies : "");
                tempProfile.setIntro(intro != null ? intro : "");
                request.setAttribute("profile", tempProfile);
                
                request.getRequestDispatcher("editProfile.jsp").forward(request, response);
                return;
            }
            
            // Trim inputs
            studentId = studentId.trim();
            name = name.trim();
            program = program.trim();
            email = email.trim();
            hobbies = hobbies != null ? hobbies.trim() : "";
            intro = intro != null ? intro.trim() : "";
            
            // Check if Student ID already exists (excluding current profile)
            ProfileDAO dao = new ProfileDAO();
            ProfileBean existingProfile = dao.findById(id);
            
            if (existingProfile != null && 
                !existingProfile.getStudentId().equals(studentId) && 
                dao.studentIdExists(studentId)) {
                
                String errorMessage = "<span style='color: #dc3545; font-weight: bold;'>⚠️ Student ID <strong style='color: #dc3545;'>'" + 
                    studentId + "'</strong> already exists! Please use a different Student ID.</span>";
                request.setAttribute("error", errorMessage);
                
                ProfileBean tempProfile = new ProfileBean();
                tempProfile.setId(id);
                tempProfile.setStudentId(studentId);
                tempProfile.setName(name);
                tempProfile.setProgram(program);
                tempProfile.setEmail(email);
                tempProfile.setHobbies(hobbies);
                tempProfile.setIntro(intro);
                request.setAttribute("profile", tempProfile);
                
                request.getRequestDispatcher("editProfile.jsp").forward(request, response);
                return;
            }
            
            // Update profile
            ProfileBean profile = new ProfileBean();
            profile.setId(id);
            profile.setStudentId(studentId);
            profile.setName(name);
            profile.setProgram(program);
            profile.setEmail(email);
            profile.setHobbies(hobbies);
            profile.setIntro(intro);
            
            dao.update(profile);
            
            // Set success message
            request.setAttribute("success", 
                "<span style='color: #28a745; font-weight: bold;'>✓ Profile updated successfully!</span>");
            
            // Get updated profile list
            List<ProfileBean> profiles = dao.findAll();
            request.setAttribute("profiles", profiles);
            request.setAttribute("totalProfiles", profiles.size());
            
            // Forward to viewProfiles.jsp
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", 
                "<span style='color: #dc3545; font-weight: bold;'>Error updating profile: " + e.getMessage() + "</span>");
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        }
    }
}
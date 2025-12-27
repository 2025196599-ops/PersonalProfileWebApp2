package com.example.profile;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String studentId = request.getParameter("studentId");
            String name = request.getParameter("name");
            String program = request.getParameter("program");
            String email = request.getParameter("email");
            String hobbies = request.getParameter("hobbies");
            String intro = request.getParameter("intro");


            if (studentId == null || studentId.trim().isEmpty() ||
                name == null || name.trim().isEmpty() ||
                program == null || program.trim().isEmpty() ||
                email == null || email.trim().isEmpty()) {

                request.setAttribute("error", "<span style='color: #dc3545; font-weight: bold;'>⚠️ Please fill in all required fields.</span>");
                

                ProfileBean tempProfile = new ProfileBean();
                tempProfile.setStudentId(studentId != null ? studentId : "");
                tempProfile.setName(name != null ? name : "");
                tempProfile.setProgram(program != null ? program : "");
                tempProfile.setEmail(email != null ? email : "");
                tempProfile.setHobbies(hobbies != null ? hobbies : "");
                tempProfile.setIntro(intro != null ? intro : "");
                request.setAttribute("tempProfile", tempProfile);
                
                request.getRequestDispatcher("profile.jsp").forward(request, response);
                return;
            }


            studentId = studentId.trim();
            name = name.trim();
            program = program.trim();
            email = email.trim();
            hobbies = hobbies != null ? hobbies.trim() : "";
            intro = intro != null ? intro.trim() : "";


            ProfileDAO dao = new ProfileDAO();
            if (dao.studentIdExists(studentId)) {
                
                String errorMessage = "<span style='color: #dc3545; font-weight: bold;'>⚠️ Student ID <strong style='color: #dc3545;'>'" + studentId + "'</strong> already exists! Please use a different Student ID.</span>";
                request.setAttribute("error", errorMessage);
                
                ProfileBean tempProfile = new ProfileBean();
                tempProfile.setStudentId(studentId);
                tempProfile.setName(name);
                tempProfile.setProgram(program);
                tempProfile.setEmail(email);
                tempProfile.setHobbies(hobbies);
                tempProfile.setIntro(intro);
                request.setAttribute("tempProfile", tempProfile);
                
                request.getRequestDispatcher("profile.jsp").forward(request, response);
                return;
            }


            ProfileBean profile = new ProfileBean();
            profile.setStudentId(studentId);
            profile.setName(name);
            profile.setProgram(program);
            profile.setEmail(email);
            profile.setHobbies(hobbies);
            profile.setIntro(intro);

    
            boolean success = dao.insert(profile);

            if (success) {
        
                request.setAttribute("profile", profile);
                request.setAttribute("success", "<span style='color: #28a745; font-weight: bold;'>✓ Profile saved successfully!</span>");
                request.getRequestDispatcher("profile.jsp").forward(request, response);
            } else {
  
                String errorMessage = "<span style='color: #dc3545; font-weight: bold;'>⚠️ Failed to save profile to database. Please try again.</span>";
                request.setAttribute("error", errorMessage);

                ProfileBean tempProfile = new ProfileBean();
                tempProfile.setStudentId(studentId);
                tempProfile.setName(name);
                tempProfile.setProgram(program);
                tempProfile.setEmail(email);
                tempProfile.setHobbies(hobbies);
                tempProfile.setIntro(intro);
                request.setAttribute("tempProfile", tempProfile);
                
                request.getRequestDispatcher("profile.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            String errorMsg = e.getMessage();

            if (errorMsg != null && (errorMsg.contains("UK_STUDENT_ID") || 
                                     errorMsg.contains("unique constraint") || 
                                     errorMsg.contains("Duplicate entry"))) {

                String studentId = request.getParameter("studentId");
                String studentIdValue = (studentId != null && !studentId.trim().isEmpty()) ? studentId.trim() : "";
                String errorMessage = "<span style='color: #dc3545; font-weight: bold;'>⚠️ Student ID '" + studentIdValue + "' already exists in the database. Please use a different Student ID.</span>";
                request.setAttribute("error", errorMessage);
            } else {
                String errorMessage = "<span style='color: #dc3545; font-weight: bold;'>⚠️ Error: " + (errorMsg != null ? errorMsg : "Unknown error") + "</span>";
                request.setAttribute("error", errorMessage);
            }
            
            try {
                String studentId = request.getParameter("studentId");
                String name = request.getParameter("name");
                String program = request.getParameter("program");
                String email = request.getParameter("email");
                String hobbies = request.getParameter("hobbies");
                String intro = request.getParameter("intro");
                
                ProfileBean tempProfile = new ProfileBean();
                tempProfile.setStudentId(studentId != null ? studentId : "");
                tempProfile.setName(name != null ? name : "");
                tempProfile.setProgram(program != null ? program : "");
                tempProfile.setEmail(email != null ? email : "");
                tempProfile.setHobbies(hobbies != null ? hobbies : "");
                tempProfile.setIntro(intro != null ? intro : "");
                request.setAttribute("tempProfile", tempProfile);
            } catch (Exception ex) {
            }
            
            request.getRequestDispatcher("profile.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.html");
    }
}
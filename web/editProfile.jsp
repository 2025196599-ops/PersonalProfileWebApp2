<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="form-container">
        <h1>Edit Profile</h1>
        
        <c:if test="${not empty error}">
            <div class="error-message">${error}</div>
        </c:if>
        
        <form action="EditProfileServlet" method="post">
            <input type="hidden" name="id" value="${profile.id}">
            
            <label>Student ID:</label>
            <input type="text" name="studentId" value="${profile.studentId}" required>
            
            <label>Name:</label>
            <input type="text" name="name" value="${profile.name}" required>
            
            <label>Program:</label>
            <input type="text" name="program" value="${profile.program}" required>
            
            <label>Email:</label>
            <input type="email" name="email" value="${profile.email}" required>
            
            <label>Hobbies:</label>
            <input type="text" name="hobbies" value="${profile.hobbies}">
            
            <label>Self Introduction:</label>
            <textarea name="intro" rows="4">${profile.intro}</textarea>
            
            <div style="margin-top: 30px; text-align: center;">
                <input type="submit" value="Update Profile" class="btn">
                <a href="ViewProfilesServlet" class="btn btn-secondary" style="margin-left: 10px;">Cancel</a>
            </div>
        </form>
    </div>
    
    <script>
        document.querySelector('form').onsubmit = function() {
            const studentId = document.getElementsByName('studentId')[0].value.trim();
            const name = document.getElementsByName('name')[0].value.trim();
            const program = document.getElementsByName('program')[0].value.trim();
            const email = document.getElementsByName('email')[0].value.trim();
            
            // Basic validation
            if (!studentId || !name || !program || !email) {
                alert("⚠️ Please fill in all required fields!");
                return false;
            }
            
            // Email validation
            const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailRegex.test(email)) {
                alert("⚠️ Please enter a valid email address!");
                return false;
            }
        };
    </script>
</body>
</html>
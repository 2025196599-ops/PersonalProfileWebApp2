<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Your Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="profile-container">
        <h1>
            <c:choose>
                <c:when test="${not empty success}">Profile Saved</c:when>
                <c:when test="${not empty error}">Submission Result</c:when>
                <c:otherwise>Your Profile</c:otherwise>
            </c:choose>
        </h1>
        
        <!-- Success message -->
        <c:if test="${not empty success}">
            <div class="success">${success}</div>
        </c:if>
        
        <!-- Error message -->
        <c:if test="${not empty error}">
            <div class="error-container">
                <div class="error-bold">
                    ${error}
                </div>
                
                <c:if test="${not empty tempProfile}">
                    <div class="submitted-data">
                        <p style="font-weight: bold; margin-bottom: 15px;">Your submitted data:</p>
                        
                        <!-- Highlight Student ID in bold red if it's a duplicate -->
                        <c:choose>
                            <c:when test="${error.contains('already exists')}">
                                <p><strong>Student ID:</strong> 
                                    <span class="highlight-studentid">${tempProfile.studentId}</span>
                                </p>
                            </c:when>
                            <c:otherwise>
                                <p><strong>Student ID:</strong> ${tempProfile.studentId}</p>
                            </c:otherwise>
                        </c:choose>
                        
                        <p><strong>Name:</strong> ${tempProfile.name}</p>
                        <p><strong>Program:</strong> ${tempProfile.program}</p>
                        <p><strong>Email:</strong> ${tempProfile.email}</p>
                        <c:if test="${not empty tempProfile.hobbies}">
                            <p><strong>Hobbies:</strong> ${tempProfile.hobbies}</p>
                        </c:if>
                        <c:if test="${not empty tempProfile.intro}">
                            <p><strong>Introduction:</strong> ${tempProfile.intro}</p>
                        </c:if>
                    </div>
                </c:if>
            </div>
        </c:if>

        <!-- Display saved profile -->
        <c:if test="${not empty profile and empty error}">
            <div class="profile-display">
                <p><strong>Name:</strong> ${profile.name}</p>
                <p><strong>Student ID:</strong> ${profile.studentId}</p>
                <p><strong>Program:</strong> ${profile.program}</p>
                <p><strong>Email:</strong> ${profile.email}</p>
                <c:if test="${not empty profile.hobbies}">
                    <p><strong>Hobbies:</strong> ${profile.hobbies}</p>
                </c:if>
                <c:if test="${not empty profile.intro}">
                    <p><strong>Introduction:</strong> ${profile.intro}</p>
                </c:if>
            </div>
        </c:if>
            
        <c:if test="${empty profile and empty error and empty tempProfile}">
            <p style="color: #6c757d; font-style: italic;">No profile data found.</p>
        </c:if>

        <div class="action-links">
            <a href="index.html" class="btn">← Back to Form</a>
            <a href="ViewProfilesServlet" class="btn btn-secondary">View All Profiles</a>
        </div>
    </div>
    
    <!-- ID Duplicate Warning Popup -->
    <div id="idWarningPopup" class="popup-overlay popup-id-warning">
        <div class="popup-modal">
            <div class="popup-header">
                <div class="popup-icon">⚠️</div>
                <h2 class="popup-title">Duplicate Student ID</h2>
                <p class="popup-subtitle">This ID is already registered in the system</p>
                <button class="popup-close" onclick="closePopup('idWarningPopup')">×</button>
            </div>
            <div class="popup-content">
                <div class="warning-id" id="duplicateStudentId">2025196599</div>
                <p class="warning-message">
                    This Student ID is already associated with another profile.<br>
                    Please use a different Student ID to continue.
                </p>
                <button class="popup-btn popup-btn-ok" onclick="closePopup('idWarningPopup')">
                    OK, I Understand
                </button>
            </div>
        </div>
    </div>

    <script>
        // Show duplicate ID warning popup on page load if there's an error
        window.onload = function() {
            <c:if test="${not empty error and error.contains('already exists') and not empty tempProfile}">
                showIdWarningPopup('${tempProfile.studentId}');
            </c:if>
        };
        
        function showIdWarningPopup(studentId) {
            const popup = document.getElementById('idWarningPopup');
            const idElement = document.getElementById('duplicateStudentId');
            
            // Set the duplicate student ID
            idElement.textContent = studentId;
            
            // Show popup
            popup.style.display = 'block';
            document.body.style.overflow = 'hidden'; // Prevent scrolling
            
            // Add escape key listener
            document.addEventListener('keydown', function escapeHandler(e) {
                if (e.key === 'Escape') {
                    closePopup('idWarningPopup');
                    document.removeEventListener('keydown', escapeHandler);
                }
            });
        }
        
        function closePopup(popupId) {
            const popup = document.getElementById(popupId);
            popup.style.display = 'none';
            document.body.style.overflow = 'auto'; // Re-enable scrolling
        }
        
        // Close popup when clicking outside
        document.querySelectorAll('.popup-overlay').forEach(overlay => {
            overlay.addEventListener('click', function(e) {
                if (e.target === this) {
                    closePopup(this.id);
                }
            });
        });
    </script>
</body>
</html>
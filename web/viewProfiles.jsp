<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Profiles</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class='table-container'>
        <div class='header-section'>
            <h1>All Profiles</h1>
        </div>
        
        <!-- Search form -->
        <div class='search-section'>
            <form action='ViewProfilesServlet' method='get' class='search-form'>
                <input type='text' name='q' class='search-input' 
                       value='${searchQuery}' placeholder='Search by Name or Student ID'>
                <button type='submit' class='btn btn-primary'>Search</button>
            </form>
        </div>
        
        <c:if test="${not empty error}">
            <div class='error-box'>
                <h3 class='error-title'>Error</h3>
                <p class='error-text'>${error}</p>
            </div>
        </c:if>
        
        <!-- Success message -->
        <c:if test="${not empty success}">
            <div class='success-box'>
                <h3 class='success-title'>✓ Success</h3>
                <p class='success-text'>${success}</p>
            </div>
        </c:if>
        
        <c:choose>
            <c:when test="${empty profiles}">
                <div class='empty-state'>
                    <p>
                        <c:choose>
                            <c:when test="${not empty searchQuery}">
                                No profiles found matching '${searchQuery}'
                            </c:when>
                            <c:otherwise>
                                No profiles found. Be the first to add one!
                            </c:otherwise>
                        </c:choose>
                    </p>
                    <div style='margin-top: 20px;'>
                        <a href='index.html' class='btn btn-primary' style='padding: 12px 30px;'>Add New Profile</a>
                        <c:if test="${not empty searchQuery}">
                            <a href='ViewProfilesServlet' class='btn btn-secondary' style='margin-left: 10px; padding: 12px 30px;'>View All Profiles</a>
                        </c:if>
                    </div>
                </div>
            </c:when>
            
            <c:otherwise>
                <div style='overflow-x: auto;'>
                    <table class='profile-table'>
                        <thead>
                            <tr>
                                <th>Num</th>
                                <th>Student ID</th>
                                <th>Name</th>
                                <th>Program</th>
                                <th>Email</th>
                                <th>Hobbies</th>
                                <th>Introduction</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="profile" items="${profiles}" varStatus="status">
                                <tr>
                                    <td data-label='Num'>${status.index + 1}</td>
                                    <td data-label='Student ID'>
                                        <span class='student-id'>${profile.studentId}</span>
                                    </td>
                                    <td data-label='Name' class='name'>${profile.name}</td>
                                    <td data-label='Program'>
                                        <span class='program-badge'>${profile.program}</span>
                                    </td>
                                    <td data-label='Email'>
                                        <a href='mailto:${profile.email}' class='email-link'>${profile.email}</a>
                                    </td>
                                    <td data-label='Hobbies' class='hobbies-cell'>
                                        <div class='text-content'>
                                            ${empty profile.hobbies ? "—" : profile.hobbies}
                                        </div>
                                    </td>
                                    <td data-label='Introduction' class='intro-cell'>
                                        <div class='text-content'>
                                            ${empty profile.intro ? "—" : profile.intro}
                                        </div>
                                    </td>
                                    <td data-label='Actions'>
                                        <div class='action-container'>
                                            <a href='EditProfileServlet?id=${profile.id}' class='btn-success'>Edit</a>
                                            <a href='DeleteProfileServlet?id=${profile.id}' class='btn-danger' 
                                               onclick="return confirm('Are you sure you want to delete this profile?');">Delete</a>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                
                <div class='footer-section'>
                    <div class='total-count'>
                        Total: <strong>${totalProfiles}</strong> profile(s)
                        <c:if test="${not empty searchQuery}"> (filtered)</c:if>
                    </div>
                    <div class='footer-buttons'>
                        <a href='index.html' class='btn btn-primary'>Add New Profile</a>
                        
                        <!-- Reset All Data Button (only show if there are profiles) -->
                        <c:if test="${not empty profiles}">
                            <button type="button" class="btn-reset" 
                                    onclick="return confirmResetAll()">Reset All Data</button>
                        </c:if>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <!-- Hidden form for resetting all data -->
    <form id="resetForm" action="ViewProfilesServlet" method="post" style="display: none;">
        <input type="hidden" name="action" value="resetAll">
    </form>

    <!-- Delete All Confirmation Popup -->
    <div id="deleteAllPopup" class="popup-overlay popup-delete-all">
        <div class="popup-modal">
            <div class="popup-header">
                <div class="popup-icon">⚠️</div>
                <h2 class="popup-title">DELETE ALL PROFILES</h2>
                <p class="popup-subtitle">Irreversible Action - Proceed with Extreme Caution</p>
                <button class="popup-close" onclick="closePopup('deleteAllPopup')">×</button>
            </div>
            <div class="popup-content">
                <!-- Danger Zone -->
                <div class="warning-message">
                    🚨 <strong>CRITICAL WARNING</strong> 🚨<br><br>
                    You are about to <strong>permanently delete ALL ${totalProfiles} profiles</strong> from the database.<br><br>
                    <span style="color: #b30000;">• This action CANNOT be undone<br>
                    • All data will be lost forever<br>
                    • No backup will be created</span>
                </div>
                
                <!-- Stats Display -->
                <div class="delete-stats">
                    <div class="stats-item">
                        <span class="stats-label">Profiles to Delete:</span>
                        <span class="stats-value">${totalProfiles} records</span>
                    </div>
                    <div class="stats-item">
                        <span class="stats-label">Operation Type:</span>
                        <span class="stats-value">Permanent Erasure</span>
                    </div>
                    <div class="stats-item">
                        <span class="stats-label">Recovery:</span>
                        <span class="stats-value">Impossible</span>
                    </div>
                </div>
                
                <!-- Confirmation Check -->
                <div style="background: #fff8e1; padding: 20px; border-radius: 10px; margin: 20px 0; border: 2px solid #ffd54f;">
                    <div style="display: flex; align-items: center; margin-bottom: 15px;">
                        <input type="checkbox" id="confirmDelete" style="width: 25px; height: 25px; margin-right: 15px;">
                        <label for="confirmDelete" style="color: #e65100; font-weight: bold; font-size: 18px;">
                            I understand this will delete ALL data permanently
                        </label>
                    </div>
                    <p style="color: #666; font-size: 16px; margin-top: 10px;">
                        ☑️ Check this box to enable the delete button
                    </p>
                </div>
                
                <!-- Action Buttons -->
                <div class="popup-buttons">
                    <button class="popup-btn popup-btn-cancel" onclick="closePopup('deleteAllPopup')">
                        🚫 Cancel & Go Back
                    </button>
                    <button class="popup-btn popup-btn-confirm" id="finalDeleteBtn" onclick="confirmDeleteAll()" disabled>
                        💀 DELETE ALL PROFILES
                    </button>
                </div>
                
                <!-- Final Warning -->
                <div style="text-align: center; margin-top: 20px; color: #999; font-size: 14px;">
                    <i>Last chance to reconsider...</i>
                </div>
            </div>
        </div>
    </div>

    <script>
        // Replace the old confirmResetAll function
        function confirmResetAll() {
            // Show the stylish popup instead of default confirm
            showDeleteAllPopup();
            return false; // Prevent default form submission
        }
        
        function showDeleteAllPopup() {
            const popup = document.getElementById('deleteAllPopup');
            const confirmCheckbox = document.getElementById('confirmDelete');
            const deleteBtn = document.getElementById('finalDeleteBtn');
            
            // Reset checkbox and button state
            confirmCheckbox.checked = false;
            deleteBtn.disabled = true;
            
            // Show popup
            popup.style.display = 'block';
            document.body.style.overflow = 'hidden'; // Prevent scrolling
            
            // Add escape key listener
            document.addEventListener('keydown', function escapeHandler(e) {
                if (e.key === 'Escape') {
                    closePopup('deleteAllPopup');
                    document.removeEventListener('keydown', escapeHandler);
                }
            });
        }
        
        // Enable/disable delete button based on checkbox
        document.getElementById('confirmDelete')?.addEventListener('change', function() {
            const deleteBtn = document.getElementById('finalDeleteBtn');
            deleteBtn.disabled = !this.checked;
        });
        
        function closePopup(popupId) {
            const popup = document.getElementById(popupId);
            popup.style.display = 'none';
            document.body.style.overflow = 'auto'; // Re-enable scrolling
        }
        
        function confirmDeleteAll() {
            if (!document.getElementById('confirmDelete').checked) {
                alert('Please confirm by checking the box first!');
                return;
            }
            
            closePopup('deleteAllPopup');
            // Submit the reset form
            document.getElementById('resetForm').submit();
        }
        
        // Close popup when clicking outside
        document.querySelectorAll('.popup-overlay').forEach(overlay => {
            overlay.addEventListener('click', function(e) {
                if (e.target === this) {
                    closePopup(this.id);
                }
            });
        });
        
        // Highlight search terms in the table
        const searchTerm = '${searchQuery}';
        if (searchTerm && searchTerm.trim() !== '' && searchTerm.length > 0) {
            const cells = document.querySelectorAll('.profile-table td');
            const searchLower = searchTerm.toLowerCase();
            
            cells.forEach(cell => {
                const originalText = cell.textContent || cell.innerText;
                const lowerText = originalText.toLowerCase();
                
                if (lowerText.includes(searchLower)) {
                    // Simple string replacement without regex
                    const escapedTerm = searchTerm.replace(/[-\/\\^$*+?.()|[\]{}]/g, '\\$&');
                    try {
                        const regex = new RegExp(escapedTerm, 'gi');
                        cell.innerHTML = originalText.replace(regex, 
                            '<span style="background: linear-gradient(135deg, #FFD700 0%, #FFA500 100%); color: #333; padding: 2px 6px; border-radius: 4px; font-weight: bold;">$&</span>');
                    } catch(e) {
                        // If regex fails, use simple highlighting
                        const index = lowerText.indexOf(searchLower);
                        if (index !== -1 && searchTerm.length > 0) {
                            const highlighted = originalText.substring(0, index) +
                                '<span style="background: linear-gradient(135deg, #FFD700 0%, #FFA500 100%); color: #333; padding: 2px 6px; border-radius: 4px; font-weight: bold;">' +
                                originalText.substring(index, index + searchTerm.length) +
                                '</span>' +
                                originalText.substring(index + searchTerm.length);
                            cell.innerHTML = highlighted;
                        }
                    }
                }
            });
        }
    </script>
</body>
</html>
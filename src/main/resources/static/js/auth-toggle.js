/**
 * Toggles visibility of login/logout buttons based on 
 * data attributes provided by the HTML template.
 */
function toggleAuthButtons() {
    // Read the boolean value from our hidden HTML element
    const authConfig  = document.getElementById('auth-config');
	const displaySpan = document.getElementById('displayUsername');
	
    // Attributes are strings, so we compare to 'true'
    const isAuthenticated = authConfig.getAttribute('data-logged-in') === 'true';
	const username        = authConfig.getAttribute('data-username');

    const loginBtn  = document.getElementById('btnLogin');
    const logoutBtn = document.getElementById('btnLogout');
	

	if (isAuthenticated && displaySpan) {
	    displaySpan.textContent = `Welcome, ${username}!`;
	}


    if (isAuthenticated) {
        if (loginBtn) loginBtn.style.display = 'none';
        if (logoutBtn) logoutBtn.style.display = 'block';
    } else {
        if (loginBtn) loginBtn.style.display = 'block';
        if (logoutBtn) logoutBtn.style.display = 'none';
    }
}


// Execute when the DOM is fully loaded
document.addEventListener('DOMContentLoaded', toggleAuthButtons);

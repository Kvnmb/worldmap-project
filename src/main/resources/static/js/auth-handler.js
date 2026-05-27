document.addEventListener('DOMContentLoaded', function() {
    const authData = document.getElementById('auth-metadata');
    
    if (authData) {
        // Read the string from the data attribute
        const rolesString = authData.getAttribute('data-roles'); // e.g., "[ROLE_USER, ROLE_ADMIN]"
        
        // Clean up the string into a clean array
        const userRoles = rolesString
            .replace(/[\[\]]/g, '') // Remove brackets [ ]
            .split(',')             // Split into array
            .map(role => role.trim()); // Remove extra spaces

        console.log("Current User Roles:", userRoles);

        // Usage Example: Check for a specific role
        if (userRoles.includes('ROLE_ADMIN')) {
            console.log("Admin privileges confirmed.");
            // Logic to show admin-specific UI features
        }
    }
});

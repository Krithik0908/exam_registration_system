// JavaScript for Exam Registration System

document.addEventListener('DOMContentLoaded', function() {
    // Calculate available seats
    updateAvailableSeats();
    
    // Add event listeners for any interactive elements
    setupEventListeners();
});

function updateAvailableSeats() {
    const availableSeatsElement = document.getElementById('availableSeats');
    if (availableSeatsElement) {
        let totalAvailable = 0;
        const enrolledElements = document.querySelectorAll('.course-card');
        
        enrolledElements.forEach(card => {
            const enrollmentText = card.querySelector('p:nth-child(5)').textContent;
            const match = enrollmentText.match(/\d+\s*\/\s*(\d+)/);
            if (match) {
                const enrolled = parseInt(enrollmentText.split('/')[0]);
                const capacity = parseInt(match[1]);
                totalAvailable += (capacity - enrolled);
            }
        });
        
        availableSeatsElement.textContent = totalAvailable;
    }
}

function setupEventListeners() {
    // Add click event to course cards for better UX
    const registerButtons = document.querySelectorAll('.course-footer .btn-success');
    registerButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            showConfirmation('Would you like to register for this course?', function() {
                // Handle registration
                alert('Registration successful!');
            });
        });
    });
    
    // Setup search functionality
    const searchInput = document.querySelector('input[name="search"]');
    if (searchInput) {
        searchInput.addEventListener('keyup', function() {
            // Could add autocomplete or live filtering here
        });
    }
}

function showConfirmation(message, onConfirm) {
    if (confirm(message)) {
        onConfirm();
    }
}

// Add smooth scrolling for internal links
document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function(e) {
        e.preventDefault();
        const target = document.querySelector(this.getAttribute('href'));
        if (target) {
            target.scrollIntoView({
                behavior: 'smooth'
            });
        }
    });
});

// Form validation
function validateForm(form) {
    const inputs = form.querySelectorAll('input[required], select[required]');
    let isValid = true;
    
    inputs.forEach(input => {
        if (!input.value.trim()) {
            input.classList.add('error');
            isValid = false;
        } else {
            input.classList.remove('error');
        }
    });
    
    return isValid;
}

// Enhanced course card hover effect
document.querySelectorAll('.course-card').forEach(card => {
    card.addEventListener('mouseenter', function() {
        this.style.cursor = 'pointer';
    });
});

console.log('Exam Registration System loaded successfully');

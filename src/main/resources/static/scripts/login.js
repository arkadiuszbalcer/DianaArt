document.addEventListener('DOMContentLoaded', () => {
    const modal = document.getElementById("loginPopup");
    const loginButton = document.getElementById("openLoginBtn");
    const closeButton = document.querySelector(".closeBtn");
    const content = document.getElementById("mainContent");
    const registerBtn = document.getElementById('registerBtn');
    const registrationForm = document.getElementById('registrationForm');

    // Obsługa modala logowania
    if (loginButton) {
        loginButton.addEventListener('click', () => {
            if (modal) modal.style.display = "block";
            if (content) content.classList.add("blur");
        });
    }

    if (closeButton) {
        closeButton.addEventListener('click', () => {
            if (modal) modal.style.display = "none";
            if (content) content.classList.remove("blur");
            if (window.history.length > 1) {
                history.back();
            } else {
                window.location.href = '/';
            }
        });

        window.addEventListener('click', (event) => {
            if (event.target === modal) {
                modal.style.display = "none";
                if (content) content.classList.remove("blur");
                if (window.history.length > 1) {
                    history.back();
                } else {
                    window.location.href = '/';
                }
            }
        });
    }

    if (registerBtn) {
        registerBtn.addEventListener('click', () => {
            window.location.href = 'http://128.204.223.15:6926/dianaart-1.0/registration';
        });
    }

    if (registrationForm) {
        registrationForm.addEventListener('submit', async function (event) {
            event.preventDefault();

            const formData = new FormData(this);
            const csrfToken = document.querySelector('meta[name="csrf-token"]').getAttribute('content');
            const email = formData.get('email');
            const password = formData.get('password');

            try {
                // Rejestracja
                const response = await fetch('http://128.204.223.15:6926/dianaart-1.0/registration', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        'X-CSRF-TOKEN': csrfToken
                    },
                    body: JSON.stringify({ email, password })
                });

                const result = await response.json();

                if (response.ok) {
                    sessionStorage.setItem('registrationStatus', 'success');
                    showMessage('Rejestracja udana');

                    // Automatyczne logowanie
                    const loginResponse = await fetch('http://128.204.223.15:6926/dianaart-1.0/login', {
                        method: 'POST',
                        headers: {
                            'Content-Type': 'application/x-www-form-urlencoded',
                            'X-CSRF-TOKEN': csrfToken
                        },
                        body: new URLSearchParams({ username: email, password })
                    });

                    if (loginResponse.ok) {
                        window.location.href = '/';
                    } else {
                        showMessage('Rejestracja udana, ale logowanie się nie powiodło.');
                    }
                } else {
                    showMessage(result.message || 'Użytkownik o podanym mailu już istnieje.');
                }

            } catch (error) {
                console.error('Błąd sieci:', error);
                showMessage('Wystąpił błąd połączenia.');
            }
        });
    }

    function showMessage(message) {
        const responseMessage = document.getElementById('responseMessage');
        if (responseMessage) {
            responseMessage.textContent = message;
            responseMessage.style.display = 'block';
            setTimeout(() => {
                responseMessage.style.display = 'none';
            }, 3000);
        }
    }

    // Redirekcja po loginie lub rejestracji
    function handleRedirection() {
        const loginStatus = sessionStorage.getItem('loginStatus');
        const registrationStatus = sessionStorage.getItem('registrationStatus');

        if (loginStatus === 'success') {
            sessionStorage.removeItem('loginStatus');
            window.location.href = '/';
        } else if (registrationStatus === 'success') {
            sessionStorage.removeItem('registrationStatus');
            window.location.href = '/';  // Zmień lub usuń w zależności od logiki strony
        }
    }

    handleRedirection();
});

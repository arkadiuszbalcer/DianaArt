let images = [];
let currentIndex = 0;
let currentRotation = 0;

document.querySelectorAll('.show-big-image-button').forEach((button, index) => {
    images.push({
        url: button.getAttribute('data-image'),
        id: button.getAttribute('data-product-id') || index
    });

    button.addEventListener('click', function (e) {
        e.preventDefault();
        currentIndex = index;
        showModalImage();
    });
});

function resetRatingStars(ratingElement) {
    const hearts = ratingElement.querySelectorAll(".heart");
    hearts.forEach(heart => {
        heart.classList.remove("filled");
        heart.classList.add("empty");
        heart.style.color = "";
    });
}

function showModalImage() {
    const modalImage = document.getElementById('duze-zdjecie');
    modalImage.src = images[currentIndex].url;
    modalImage.setAttribute('data-product-id', images[currentIndex].id);

    currentRotation = 0;
    modalImage.style.transform = 'rotate(0deg)';

    const ratingModal = document.querySelector('.rating-modal');
    if (ratingModal) {
        ratingModal.setAttribute('data-product-id', images[currentIndex].id);
        resetRatingStars(ratingModal);
    }

    document.getElementById('powieksz-obraz').style.display = 'flex';
}

document.getElementById('prev-image').addEventListener('click', function (e) {
    e.stopPropagation();
    currentIndex = (currentIndex - 1 + images.length) % images.length;
    showModalImage();
});

document.getElementById('next-image').addEventListener('click', function (e) {
    e.stopPropagation();
    currentIndex = (currentIndex + 1) % images.length;
    showModalImage();
});

document.getElementById('rotate-button').addEventListener('click', function () {
    currentRotation = (currentRotation + 90) % 360;
    document.getElementById('duze-zdjecie').style.transform = `rotate(${currentRotation}deg)`;
});

document.querySelector('.zamknij-obraz').addEventListener('click', function () {
    document.getElementById('powieksz-obraz').style.display = 'none';
});

document.getElementById('powieksz-obraz').addEventListener('click', function (e) {
    if (e.target === this) {
        this.style.display = 'none';
    }
});

let touchStartX = 0;
let touchEndX = 0;
const swipeThreshold = 50;
const modal = document.getElementById('powieksz-obraz');

modal.addEventListener('touchstart', function(e) {
    touchStartX = e.changedTouches[0].screenX;
}, {passive: true});

modal.addEventListener('touchend', function(e) {
    touchEndX = e.changedTouches[0].screenX;
    handleGesture();
}, {passive: true});

function handleGesture() {
    const ratingModal = document.querySelector('.rating-modal');

    if (touchEndX < touchStartX - swipeThreshold) {
        currentIndex = (currentIndex + 1) % images.length;
        if (ratingModal) resetRatingStars(ratingModal);
        showModalImage();
    }

    if (touchEndX > touchStartX + swipeThreshold) {
        currentIndex = (currentIndex - 1 + images.length) % images.length;
        if (ratingModal) resetRatingStars(ratingModal);
        showModalImage();
    }
}

// ------------
// Rating z event delegation na modal
// ------------

document.addEventListener("DOMContentLoaded", function () {
    const csrfToken = document.querySelector('meta[name="csrf-token"]')?.getAttribute('content');

    function showMessage(message) {
        const messageContainer = document.getElementById('message-container');
        if (messageContainer) {
            messageContainer.textContent = message;
            messageContainer.style.display = 'block';
            setTimeout(() => {
                messageContainer.style.display = 'none';
            }, 3000);
        }
    }

    function markAsFilled(hearts, index) {
        hearts.forEach((heart, idx) => {
            heart.classList.toggle("filled", idx <= index);
            heart.classList.toggle("empty", idx > index);
            heart.style.color = idx <= index ? 'red' : '';
        });
    }

    const ratingModal = document.querySelector('.rating-modal');

    if (ratingModal) {
        ratingModal.addEventListener('click', function (e) {
            if (e.target.classList.contains('heart')) {
                const hearts = Array.from(this.querySelectorAll('.heart'));
                const index = hearts.indexOf(e.target);
                const ratingValue = index + 1;
                const productId = this.getAttribute('data-product-id');

                fetch(`http://128.204.223.15:6926/dianaart-1.0/product/${productId}/rating`, {
                    method: "POST",
                    headers: {
                        'X-CSRF-TOKEN': csrfToken,
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        productId: productId,
                        rating: ratingValue
                    })
                })
                    .then(response => {
                        if (!response.ok) {
                            throw new Error("Musisz być zalogowany.");
                        }
                        return response.text();
                    })
                    .then(msg => {
                        console.log("Ocena zapisana:", msg);
                        showMessage("Ocena zapisana");
                        markAsFilled(hearts, index);
                    })
                    .catch(error => {
                        console.error("Błąd przy ocenianiu:", error);
                        showMessage("Musisz być zalogowany, aby ocenić produkt.");
                    });
            }
        });

        ratingModal.addEventListener('mouseover', function (e) {
            if (e.target.classList.contains('heart')) {
                const hearts = Array.from(this.querySelectorAll('.heart'));
                const index = hearts.indexOf(e.target);
                hearts.forEach((heart, idx) => {
                    heart.style.color = idx <= index ? 'red' : '';
                });
            }
        });

        // ✅ poprawiony mouseout — nie nadpisuje klikniętych
        ratingModal.addEventListener('mouseout', function (e) {
            if (e.target.classList.contains('heart')) {
                const hearts = Array.from(this.querySelectorAll('.heart'));
                hearts.forEach(heart => {
                    if (!heart.classList.contains('filled')) {
                        heart.style.color = '';
                    }
                });
            }
        });
    }
});

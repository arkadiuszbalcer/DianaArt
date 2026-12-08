document.addEventListener('DOMContentLoaded', () => {
    initializeCart();
    updateButtonStates();
    initializeProductSearch();
    initializeSorting();
});

function initializeCart() {
    const csrfToken = document.querySelector('meta[name="csrf-token"]').getAttribute('content');

    // Zwiększanie/mniejszenie ilości produktów
    document.querySelectorAll('.update-quantity').forEach(button => {
        button.addEventListener('click', function () {
            const productId = this.getAttribute('data-product-id');
            const action = this.getAttribute('data-action');
            const quantityElement = this.closest('.product-item').querySelector('.quantity-value');
            const delta = action === 'increase' ? 1 : -1;

            fetch(`http://128.204.223.15:6926/dianaart-1.0/shoppingCart/Quantity/${productId}`, {
                method: 'PATCH',
                headers: {
                    'X-CSRF-TOKEN': csrfToken,
                    'Content-Type': 'application/json'
                },
                credentials:"include",
                body: JSON.stringify({id: productId, quantity: delta })
            })
                .then(response => response.json())
                .then(data => {
                    if (data.success) {
                        quantityElement.textContent = data.cartItem.quantity;
                        updateButtonStates();
                        updateCartDisplay(data);
                    } else {
                        alert('Błąd przy aktualizacji ilości produktu');
                    }
                })
                .catch(() => alert('Błąd przy aktualizacji ilości produktu'));
        });
    });

    // Usuwanie produktów
    document.querySelectorAll('.remove-product-form button[type="submit"]').forEach(button => {
        button.addEventListener('click', function (event) {
            event.preventDefault();
            const form = this.closest('.remove-product-form');
            const productId = form.querySelector('input[name="productId"]').value;

            fetch(form.action, {
                method: 'DELETE',
                headers: {
                    'X-CSRF-TOKEN': csrfToken,
                    'Content-Type': 'application/json'
                },
                credentials: "include",
                body: JSON.stringify({ productId })
            })
                .then(response => response.json())
                .then(data => {
                    if (data.success) {
                        form.closest('.product-item').remove();
                        updateButtonStates();
                        updateCartDisplay(data);
                    } else {
                        alert('Błąd przy usuwaniu produktu');
                    }
                })
                .catch(() => alert('Błąd przy usuwaniu produktu'));
        });
    });

    // Dodawanie produktów do koszyka
    document.querySelectorAll('.add-to-cart-form').forEach(form => {
        form.addEventListener('submit', function(event) {
            event.preventDefault();
            const formData = new FormData(form);
            const productId = formData.get('productId');
            const quantity = formData.get('quantity');
            const orderDate = new Date().toISOString();

            fetch('http://128.204.223.15:6926/dianaart-1.0/shoppingCart/product', {
                method: 'POST',
                headers: {
                    'X-CSRF-TOKEN': csrfToken,
                    'Content-Type': 'application/json'
                },
                credentials: "include",
                body: JSON.stringify({
                    productId: Number(productId),
                    quantity: Number(quantity),
                    orderDate: orderDate
                })
            })
                .then(response => response.json())
                .then(data => {
                    if (data.success) {
                        updateCartDisplay(data);
                        showMessage('Produkt został pomyślnie dodany do koszyka');
                    } else {
                        showMessage('Produkt nie został dodany do koszyka');
                    }
                })
                .catch(error => {
                    console.error('Error adding product to cart:', error);
                    showMessage('Musisz być zalogowany, aby dodać produkt do koszyka');
                });
        });
    });
}

// Funkcja aktualizująca licznik i sumę koszyka
function updateCartDisplay(data) {
    const cartCountElement = document.getElementById('cart-count');
    if (cartCountElement) cartCountElement.textContent = data.cartCount ?? 0;

    const totalOrderSumElement = document.querySelector('.total-order-sum');
    if (totalOrderSumElement) {
        const sum = parseFloat(data.totalOrderSum) || 0;
        totalOrderSumElement.textContent = sum.toFixed(2);
    }
}

// Blokada przycisków zmniejszania ilości
function updateButtonStates() {
    document.querySelectorAll('.product-item').forEach(item => {
        const quantityElement = item.querySelector('.quantity-value');
        const decreaseButton = item.querySelector('.update-quantity[data-action="decrease"]');
        if (decreaseButton) decreaseButton.disabled = parseInt(quantityElement.textContent) <= 1;
    });
}

// Wyszukiwanie produktów
function initializeProductSearch() {
    const searchInput = document.getElementById('searchInput');
    const productList = document.getElementById('productList');
    const noResultsMessage = document.getElementById('noResultsMessage');
    if (!searchInput || !productList) return;

    const products = productList.querySelectorAll('.product');
    searchInput.addEventListener('input', () => {
        const query = searchInput.value.toLowerCase();
        let foundAny = false;

        products.forEach(product => {
            const name = product.querySelector('h3')?.textContent.toLowerCase() || '';
            const price = product.querySelector('p')?.textContent.toLowerCase() || '';
            if (name.includes(query) || price.includes(query)) {
                product.style.display = '';
                foundAny = true;
            } else {
                product.style.display = 'none';
            }
        });

        if (noResultsMessage) {
            noResultsMessage.style.display = foundAny ? 'none' : 'block';
        }
    });
}

// Sortowanie produktów
function initializeSorting() {
    const sortAscButton = document.getElementById('sortAsc');
    const sortDescButton = document.getElementById('sortDesc');
    const productList = document.getElementById('productList');
    if (!productList) return;

    const products = Array.from(productList.getElementsByClassName('product'));

    sortAscButton?.addEventListener('click', () => {
        const sortedProducts = products.sort((a, b) =>
            parseFloat(a.querySelector('.product-price span').textContent) -
            parseFloat(b.querySelector('.product-price span').textContent)
        );
        displaySortedProducts(sortedProducts, productList);
    });

    sortDescButton?.addEventListener('click', () => {
        const sortedProducts = products.sort((a, b) =>
            parseFloat(b.querySelector('.product-price span').textContent) -
            parseFloat(a.querySelector('.product-price span').textContent)
        );
        displaySortedProducts(sortedProducts, productList);
    });
}

function displaySortedProducts(sortedProducts, productList) {
    productList.innerHTML = '';
    sortedProducts.forEach(product => productList.appendChild(product));
}

// Wyświetlanie wiadomości użytkownikowi
function showMessage(message) {
    const messageContainer = document.getElementById('message-container');
    if (messageContainer) {
        messageContainer.textContent = message;
        messageContainer.style.display = 'block';
        setTimeout(() => messageContainer.style.display = 'none', 3000);
    }
}

document.addEventListener("DOMContentLoaded", function () {
    const csrfToken = document.querySelector('meta[name="csrf-token"]')?.getAttribute('content');
    document.querySelectorAll(".rating").forEach(rating => {
        const hearts = rating.querySelectorAll(".heart");
        const productId = rating.getAttribute("data-product-id");

        hearts.forEach((heart, index) => {
            const ratingValue = index + 1;

            // Hover efekt
            heart.addEventListener("mouseenter", () => highlightHearts(hearts, index));
            heart.addEventListener("mouseleave", () => clearHover(hearts));

            // Kliknięcie = zapis oceny
            heart.addEventListener("click", () => {
                saveRating(productId, ratingValue, csrfToken);
                markAsFilled(hearts, index);
            });
        });
    });


    function highlightHearts(hearts, index) {
        hearts.forEach((heart, idx) => heart.style.color = idx <= index ? "red" : "");
    }

    function clearHover(hearts) {
        hearts.forEach(heart => heart.style.color = "");
    }

    function markAsFilled(hearts, index) {
        hearts.forEach((heart, idx) => {
            heart.classList.toggle("filled", idx <= index);
            heart.classList.toggle("empty", idx > index);
        });
    }

    function attachModalHearts(modalRating) {
        const hearts = modalRating.querySelectorAll(".heart");
        hearts.forEach((heart, index) => {
            const ratingValue = index + 1;

            heart.addEventListener("mouseenter", () => highlightHearts(hearts, index));
            heart.addEventListener("mouseleave", () => clearHover(hearts));

            heart.addEventListener("click", () => {
                const productId = modalRating.getAttribute("data-product-id");
                saveRating(productId, ratingValue, csrfToken);
                markAsFilled(hearts, index);

                // Aktualizacja średniej oceny w liście produktów
                const ratingDiv = document.querySelector(`.rating[data-product-id='${productId}']`);
                if (ratingDiv) {
                    const avgText = ratingDiv.querySelector(".average-rating-text");
                    const modalAvgText = modalRating.querySelector(".average-rating-text");
                    if (avgText && modalAvgText) avgText.textContent = modalAvgText.textContent;
                }
            });
        });
    }

    function saveRating(productId, rating, csrfToken) {
        if (!productId) {
            console.error("Nieprawidłowy productId w modalu lub liście");
            return;
        }

        fetch(`http://128.204.223.15:6926/dianaart-1.0/product/${productId}/rating`, { // Twój backend oczekuje /rating
            method: "POST",
            headers: {
                'X-CSRF-TOKEN': csrfToken,
                'Content-Type': 'application/json'
            },
            credentials: "include",
            body: JSON.stringify({ productId: Number(productId), rating: rating })
        })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    showMessage("Ocena zapisana");

                    // Aktualizacja średniej oceny w liście i w modalu
                    const ratingDiv = document.querySelector(`.rating[data-product-id='${productId}']`);
                    if (ratingDiv) {
                        const avgText = ratingDiv.querySelector(".average-rating-text");
                        if (avgText) avgText.textContent = data.averageRating;
                    }

                    const modalRating = document.querySelector(`.rating-modal[data-product-id='${productId}']`);
                    if (modalRating) {
                        const modalAvgText = modalRating.querySelector(".average-rating-text");
                        if (modalAvgText) modalAvgText.textContent = data.averageRating;
                    }

                } else {
                    showMessage(data.error || "Nie udało się zapisać oceny");
                }
            })
            .catch(error => {
                console.error("Błąd przy ocenianiu:", error);
                showMessage("Musisz być zalogowany, aby ocenić produkt.");
            });
    }
});
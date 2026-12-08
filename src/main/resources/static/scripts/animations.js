let currentPage = 0;
let totalPages = 0;
let selectedCategory = null;
let selectedDistrict = null;
const pageSize = 80;
const wybranePunkty = [];

let dzielniceGeoJSON = null;
let allCategoryData = []; // cache do filtrowania lokalnego

function pointInPolygon(point, polygon) {
    const [x, y] = point;
    let inside = false;

    for (let ring of polygon) {
        let j = ring.length - 1;
        for (let i = 0; i < ring.length; i++) {
            let xi = ring[i][0], yi = ring[i][1];
            let xj = ring[j][0], yj = ring[j][1];

            let intersect = ((yi > y) !== (yj > y)) &&
                (x < ((xj - xi) * (y - yi)) / (yj - yi) + xi);
            if (intersect) inside = !inside;
            j = i;
        }
    }

    return inside;
}

function findDistrict(lat, lon) {
    if (!dzielniceGeoJSON) return null;
    const point = [lon, lat];

    for (const feature of dzielniceGeoJSON.features) {
        const districtName = feature.properties.name || feature.properties.nazwa || "Nieznana dzielnica";
        if (districtName.toLowerCase() === "warszawa") continue;

        const geometry = feature.geometry;
        if (geometry.type === "Polygon") {
            if (pointInPolygon(point, geometry.coordinates)) return districtName;
        } else if (geometry.type === "MultiPolygon") {
            for (const polygon of geometry.coordinates) {
                if (pointInPolygon(point, polygon)) return districtName;
            }
        }
    }
    return null;
}

async function loadDistricts() {
    try {
        const res = await fetch('data/warszawa-dzielnice.geojson');
        dzielniceGeoJSON = await res.json();
    } catch (e) {
        console.error("Błąd ładowania dzielnic", e);
    }
}

function loadCategoriesWithDistricts() {
    fetch('/dianaart-1.0/api/attractions?page=0&size=1000')
        .then(res => res.json())
        .then(data => {
            const attractions = data.content;
            const container = document.getElementById('category-container');
            container.innerHTML = '';

            // PRZYCISK "WSZYSTKIE" Z FILTROWANIEM PO DZIELNICACH
            const allWrapper = document.createElement('div');
            allWrapper.classList.add('category-wrapper');

            const allLink = document.createElement('a');
            allLink.href = '#';
            allLink.textContent = 'Wszystkie';
            allLink.classList.add('category-button');

            allLink.onclick = (e) => {
                e.preventDefault();

                const isActive = allWrapper.classList.contains('active');

                // Zamknij wszystkie aktywne kategorie i submenu
                document.querySelectorAll('.category-wrapper').forEach(w => {
                    w.classList.remove('active');
                    const sub = w.querySelector('.district-submenu');
                    if (sub) sub.style.display = 'none';
                });

                if (isActive) {
                    // Jeśli ponownie kliknięto "Wszystkie" i było aktywne, to ukryj submenu i resetuj filtry
                    selectedCategory = null;
                    selectedDistrict = null;
                    currentPage = 0;
                    allCategoryData = [];
                    loadAttractions();
                    // allWrapper już nie ma klasy active i submenu jest ukryte dzięki pętli powyżej
                } else {
                    // Aktywuj "Wszystkie" i pokaż submenu
                    selectedCategory = null;
                    selectedDistrict = null;
                    currentPage = 0;
                    allCategoryData = [];
                    loadAttractions();

                    allWrapper.classList.add('active');
                    allSubmenu.style.display = 'block';
                }
            };


            allWrapper.appendChild(allLink);

            // Submenu z dzielnicami (dla "Wszystkie")
            const allSubmenu = document.createElement('div');
            allSubmenu.classList.add('district-submenu');

            const allDistrictLink = document.createElement('a');
            allDistrictLink.href = '#';
            allDistrictLink.textContent = 'Wszystkie dzielnice';
            allDistrictLink.onclick = (e) => {
                e.preventDefault();
                selectedCategory = null;
                selectedDistrict = null;
                currentPage = 0;
                allCategoryData = [];
                loadAttractions();
            };
            allSubmenu.appendChild(allDistrictLink);

            // Unikalne dzielnice z danych
            const allDistricts = new Set();
            attractions.forEach(attr => {
                const district = findDistrict(attr.latlng?.lat, attr.latlng?.lng);
                if (district) allDistricts.add(district);
            });

            allDistricts.forEach(district => {
                const distLink = document.createElement('a');
                distLink.href = '#';
                distLink.textContent = district;
                distLink.onclick = (e) => {
                    e.preventDefault();
                    selectedCategory = null;
                    selectedDistrict = district;
                    currentPage = 0;
                    allCategoryData = [];
                    loadAttractions();
                    allSubmenu.style.display = 'none';
                    allWrapper.classList.remove('active');
                };
                allSubmenu.appendChild(distLink);
            });

            allWrapper.appendChild(allSubmenu);
            container.appendChild(allWrapper);

            // KATEGORIE Z WŁASNYMI DZIELNICAMI
            const categoryMap = new Map();
            attractions.forEach(attr => {
                const cat = attr.category;
                const district = findDistrict(attr.latlng?.lat, attr.latlng?.lng);
                if (!cat || !district) return;

                if (!categoryMap.has(cat)) categoryMap.set(cat, new Set());
                categoryMap.get(cat).add(district);
            });

            categoryMap.forEach((districts, category) => {
                const wrapper = document.createElement('div');
                wrapper.classList.add('category-wrapper');

                const catBtn = document.createElement('a');
                catBtn.href = '#';
                catBtn.classList.add('category-button');
                catBtn.textContent = category;

                catBtn.onclick = (e) => {
                    e.preventDefault();

                    const isActive = wrapper.classList.contains('active');

                    // Zamknij wszystkie aktywne kategorie i submenu
                    document.querySelectorAll('.category-wrapper').forEach(w => {
                        w.classList.remove('active');
                        const sub = w.querySelector('.district-submenu');
                        if (sub) sub.style.display = 'none';
                    });

                    if (isActive) {
                        // Jeśli kliknięto ponownie – resetuj filtry i nie pokazuj submenu
                        selectedCategory = null;
                        selectedDistrict = null;
                        currentPage = 0;
                        allCategoryData = [];
                        loadAttractions();
                    } else {
                        // Ustaw jako aktywną i pokaż submenu
                        wrapper.classList.add('active');
                        submenu.style.display = 'block';

                        selectedCategory = category;
                        selectedDistrict = null;
                        currentPage = 0;
                        allCategoryData = [];
                        loadAttractions();
                    }
                };


                const submenu = document.createElement('div');
                submenu.classList.add('district-submenu');

                districts.forEach(district => {
                    const distLink = document.createElement('a');
                    distLink.href = '#';
                    distLink.textContent = district;
                    distLink.onclick = (e) => {
                        e.preventDefault();
                        selectedCategory = category;
                        selectedDistrict = district;
                        currentPage = 0;
                        allCategoryData = [];
                        loadAttractions();
                        submenu.style.display = 'none';
                        wrapper.classList.remove('active');
                    };
                    submenu.appendChild(distLink);
                });

                wrapper.appendChild(catBtn);
                wrapper.appendChild(submenu);
                container.appendChild(wrapper);
            });
        })
        .catch(console.error);
}


function loadAttractions() {
    if (selectedCategory && selectedDistrict) {
        if (allCategoryData.length === 0) {
            fetch(`/dianaart-1.0/api/attractions?page=0&size=1000&category=${encodeURIComponent(selectedCategory)}`)
                .then(res => res.json())
                .then(data => {
                    allCategoryData = data.content || [];
                    applyDistrictFilterAndPaginate();
                })
                .catch(console.error);
        } else {
            applyDistrictFilterAndPaginate();
        }
    } else if (!selectedCategory && selectedDistrict) {
        // 🆕 NOWY BLOK DLA: "Wszystkie" + dzielnica
        if (allCategoryData.length === 0) {
            fetch(`/dianaart-1.0/api/attractions?page=0&size=1000`)
                .then(res => res.json())
                .then(data => {
                    allCategoryData = data.content || [];
                    applyDistrictFilterAndPaginate();
                })
                .catch(console.error);
        } else {
            applyDistrictFilterAndPaginate();
        }
    } else {
        let url = `/dianaart-1.0/api/attractions?page=${currentPage}&size=${pageSize}`;
        if (selectedCategory) {
            url += `&category=${encodeURIComponent(selectedCategory)}`;
        }

        fetch(url)
            .then(res => res.json())
            .then(data => {
                renderAttractions({ content: data.content || [] });
                renderPagination(data.totalPages, data.number);
            })
            .catch(console.error);
    }
}


function applyDistrictFilterAndPaginate() {
    const filtered = allCategoryData.filter(attr => {
        if (!attr.latlng) return false;
        const district = findDistrict(attr.latlng.lat, attr.latlng.lng);
        return district === selectedDistrict;
    });

    const totalFilteredPages = Math.ceil(filtered.length / pageSize);
    const start = currentPage * pageSize;
    const paged = filtered.slice(start, start + pageSize);

    renderAttractions({ content: paged });
    renderPagination(totalFilteredPages, currentPage);
}

function renderAttractions(page) {
    const container = document.querySelector('.card-container');
    container.innerHTML = "";

    if (!page.content.length) {
        container.innerHTML = '<p><em>Brak atrakcji do wyświetlenia.</em></p>';
        return;
    }

    page.content.forEach(attraction => {
        let districtName = '';
        if (attraction.latlng && dzielniceGeoJSON) {
            districtName = findDistrict(attraction.latlng.lat, attraction.latlng.lng) || '';
        }

        const photo = attraction.photo;
        const imgHtml = photo
            ? `<a href="${photo.url}" target="_blank">
                    <img src="${photo.thumb}" alt="${photo.alt || photo.desc || 'Zdjęcie'}" class="attraction-thumbnail" />
               </a>`
            : `<div class="image-placeholder shimmer"><span class="no-image-text">Brak zdjęcia</span></div>`;

        const card = document.createElement('div');
        card.classList.add('card');

        let buttonHtml = '';
        if (attraction.latlng?.lat && attraction.latlng?.lng) {
            buttonHtml = `
                <button class="add-to-map-button"
                    data-lat="${attraction.latlng.lat}" 
                    data-lon="${attraction.latlng.lng}" 
                    data-name="${attraction.name}">
                    Dodaj do trasy
                </button>`;
        }

        card.innerHTML = `
            <h2>${attraction.name}</h2>
            <div class="thumbnail-container">${imgHtml}</div>
            <div class="description collapsed">${attraction.description || ''}</div>
            <button class="toggle-button">Czytaj więcej</button>
            <p><strong>Status:</strong> ${attraction.status || ''}</p>
            <div class="extra-info" style="display: none;">
                <p><strong>Godziny:</strong> ${attraction.hours || ''}</p>
                <p><strong>Bilety:</strong> ${attraction.tickets || ''}</p>
                <p><strong>Kategoria:</strong> ${attraction.category || ''}</p>
                <p><strong>Lokalizacja:</strong> ${attraction.street || ''}</p>
                <p><strong>Dzielnica:</strong> ${districtName}</p>
                ${attraction.www ? `<a href="${attraction.www}" target="_blank">Przejdź do strony</a>` : ''}
            </div>
            ${buttonHtml}
        `;

        container.appendChild(card);
    });

    initToggleButtons();
    initAddToMapButtons();
}

function renderPagination(total, current) {
    totalPages = total;
    currentPage = current;
    const container = document.querySelector('.pagination');
    container.innerHTML = "";

    const ul = document.createElement('ul');
    const maxVisible = 5;
    const half = Math.floor(maxVisible / 2);
    let start = Math.max(0, current - half);
    let end = Math.min(total, start + maxVisible);
    if (end - start < maxVisible) start = Math.max(0, end - maxVisible);

    if (current > 0) ul.appendChild(createPageLink('«', current - 1));
    for (let i = start; i < end; i++) {
        ul.appendChild(createPageLink(i + 1, i, i === current));
    }
    if (current < total - 1) ul.appendChild(createPageLink('»', current + 1));

    container.appendChild(ul);
}

function createPageLink(label, pageNumber, active = false) {
    const li = document.createElement('li');
    const a = document.createElement('a');
    a.href = '#';
    a.textContent = label;
    if (active) {
        a.classList.add('active');
        a.style.pointerEvents = 'none';
        a.style.cursor = 'default';
    } else {
        a.onclick = (e) => {
            e.preventDefault();
            currentPage = pageNumber;
            loadAttractions();
        };
    }
    li.appendChild(a);
    return li;
}

function initToggleButtons() {
    document.querySelectorAll('.toggle-button').forEach(button => {
        button.onclick = () => {
            const card = button.closest('.card');
            const desc = card.querySelector('.description');
            const extra = card.querySelector('.extra-info');

            const expanded = desc.classList.toggle('expanded');
            extra.style.display = expanded ? 'block' : 'none';
            button.textContent = expanded ? 'Zwiń' : 'Czytaj więcej';
        };
    });
}

function initAddToMapButtons() {
    document.querySelectorAll('.add-to-map-button').forEach(button => {
        button.onclick = () => {
            const lat = button.dataset.lat;
            const lon = button.dataset.lon;
            const name = button.dataset.name;

            if (!lat || !lon) {
                alert("Ta atrakcja nie ma podanych współrzędnych.");
                return;
            }

            if (wybranePunkty.length >= 10) {
                alert("Google Maps obsługuje maksymalnie 10 punktów.");
                return;
            }

            const isDuplicate = wybranePunkty.some(p =>
                Number(p.lat) === Number(lat) && Number(p.lon) === Number(lon)
            );
            if (isDuplicate) {
                alert("Ta atrakcja już została dodana.");
                return;
            }

            wybranePunkty.push({ lat, lon, name });

            const toggleBtn = document.getElementById('toggle-side-info');
            const sideContent = document.getElementById('side-info-content');
            if (toggleBtn && sideContent?.classList.contains('hidden')) {
                toggleBtn.classList.add('blinking');
            }

            updateMapLink();
        };
    });
}

function removePoint(index) {
    wybranePunkty.splice(index, 1);
    updateMapLink();
}

function updateMapLink() {
    const container = document.getElementById('map-link-container');
    const listContainer = document.getElementById('selected-points-container');
    const toggleBtn = document.getElementById('toggle-map-link-btn');

    if (!container || !listContainer) return;

    if (wybranePunkty.length < 2) {
        container.innerHTML = `<p><em>Dodaj co najmniej 2 atrakcje, aby zobaczyć trasę.</em></p>`;
    } else {
        const url = 'https://www.google.com/maps/dir/' +
            wybranePunkty.map(p => `${p.lat},${p.lon}`).join('/');

        container.innerHTML = `
            <p><strong>Trasa w Google Maps:</strong></p>
            <a href="${url}" target="_blank" rel="noopener noreferrer">Pokaż trasę w Google Maps</a>
        `;

        if (toggleBtn) {
            toggleBtn.classList.add('blinking');
        }
    }

    listContainer.innerHTML = `
        <ul>
            ${wybranePunkty.map((p, i) => `
                <li>
                    ${p.name}
                    <button onclick="removePoint(${i})">Usuń</button>
                </li>
            `).join('')}
        </ul>
    `;
}

document.addEventListener('DOMContentLoaded', async () => {
    await loadDistricts();
    loadCategoriesWithDistricts();
    loadAttractions();

    const toggleBtn = document.getElementById('toggle-side-info');
    const sideContent = document.getElementById('side-info-content');

    toggleBtn?.addEventListener('click', () => {
        sideContent.classList.toggle('hidden');
        toggleBtn.textContent = sideContent.classList.contains('hidden') ? 'Pokaż trasę ▼' : 'Zwiń ▲';
        if (!sideContent.classList.contains('hidden')) {
            toggleBtn.classList.remove('blinking');
        }
    });

    const burger = document.getElementById('burger-toggle');
    const categories = document.getElementById('category-container');
    burger?.addEventListener('click', () => {
        categories.classList.toggle('show');
    });
});
// Pokaż przycisk, gdy przewiniemy w dół 100px
window.onscroll = function() {
    const btn = document.getElementById('scrollToTopBtn');
    if (!btn) return;

    if (document.body.scrollTop > 100 || document.documentElement.scrollTop > 100) {
        btn.style.display = "block";
    } else {
        btn.style.display = "none";
    }
};

// Po kliknięciu przewiń na górę
document.getElementById('scrollToTopBtn').onclick = function() {
    window.scrollTo({ top: 0, behavior: 'smooth' });
};

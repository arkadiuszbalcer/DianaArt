
async function loadWeatherShort() {
    try {
        const response = await fetch('/dianaart-1.0/api/attractions/weather');
        if (!response.ok) {
            throw new Error('Błąd sieci');
        }
        const data = await response.json();

        const day = data.day;
        const weatherDiv = document.getElementById('weather-info-short');
        weatherDiv.innerHTML = `
            <div class="date"><p>${data.date}</p></div>
            <img src="${day.iconPath}" alt="Ikona pogody na dzień" class="weather-icon" />
            <p>${day.temp_min}°C - ${day.temp_max}°C</p>
           
        `;
    } catch (error) {
        document.getElementById('weather-info').textContent = 'Nie udało się załadować danych.';
        console.error(error);
    }
}
async function loadWeather5Days() {
    try {
        const response = await fetch('/dianaart-1.0/api/attractions/weather/forecast');
        if (!response.ok) {
            throw new Error('Błąd sieci');
        }
        const data = await response.json();

        // data to tablica 5 elementów
        const weatherDiv = document.getElementById('weather-info-5days');

        let html = '';

        data.forEach(dayForecast => {
            html += `
                <div class="forecast-day">
                    <div class="date"><p>${dayForecast.date}</p></div>
                    <img src="${dayForecast.day.iconPath}" alt="Ikona pogody na dzień" class="weather-icon" />
                    <p>${dayForecast.day.temp_min}°C - ${dayForecast.day.temp_max}°C</p>
                </div>
            `;
        });

        weatherDiv.innerHTML = html;

    } catch (error) {
        document.getElementById('weather-info-5days').textContent = 'Nie udało się załadować danych.';
        console.error(error);
    }
}
document.getElementById('toggle-weather-info').addEventListener('click', () => {
    const weatherDiv = document.getElementById('weather-info-5days');
    const toggleWeatherBtn = document.getElementById('toggle-weather-info');


    const isHidden = weatherDiv.classList.toggle('hidden');
    toggleWeatherBtn.textContent = isHidden
        ?'Pokaż pogodę ▼'
        :'Ukryj pogodę ▲';
    document.getElementById('scrollToTopBtn').style.display = 'none';

});


// Uruchamiamy po załadowaniu strony
document.addEventListener('DOMContentLoaded', loadWeather5Days);

document.addEventListener('DOMContentLoaded', loadWeatherShort);

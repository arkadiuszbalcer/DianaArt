package pl.javastart.dianaart.weather.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import pl.javastart.dianaart.weather.weather.dto.WeatherDataDto;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {
    private final static String API_URL = "https://dobrapogoda24.pl/api/v1/weather/simple?city=warszawa&day=0&token=b44c6598826c907fff8a";
    private final static String API_URL_FORECAST = "https://dobrapogoda24.pl/api/v1/weather/simple?city=warszawa&day=%s&token=b44c6598826c907fff8a";
    private final RestTemplate restTemplate;
    private final WeatherIconService weatherIconService;

    public WeatherService(RestTemplate restTemplate, WeatherIconService weatherIconService) {
        this.restTemplate = restTemplate;
        this.weatherIconService = weatherIconService;
    }

    public WeatherDataDto fetchCurrentWeather() throws IOException {
        // Deserializujemy całą odpowiedź, czyli obiekt z polem "result" - lista atrakcji
        ResponseEntity<WeatherDataDto> responseEntity = restTemplate.getForEntity(API_URL, WeatherDataDto.class);
        WeatherDataDto body = responseEntity.getBody();
        if (body == null) {
            throw new IOException("Brak danych pogodowych");
        }
        weatherIconService.addIconPaths(body);
        return body;
    }

    public List <WeatherDataDto> fetchWeatherForFiveDays() throws IOException {
        List<WeatherDataDto> forecast =new ArrayList<>();
        for (int day = 1; day < 6; day ++) {
            String url = String.format(API_URL_FORECAST, day);

            ResponseEntity<WeatherDataDto> responseEntity = restTemplate.getForEntity(url, WeatherDataDto.class);
            WeatherDataDto body = responseEntity.getBody();
            if (body == null) {
                throw new IOException("Brak danych pogodowych");
            }
            weatherIconService.addIconPaths(body);
            forecast.add(body);
        }
            return forecast;
        }
    }



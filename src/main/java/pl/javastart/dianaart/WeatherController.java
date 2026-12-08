package pl.javastart.dianaart;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.javastart.dianaart.weather.weather.dto.WeatherDataDto;
import pl.javastart.dianaart.weather.service.WeatherService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/attractions")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather")
    public WeatherDataDto getWeather() throws IOException {
        WeatherDataDto weather = weatherService.fetchCurrentWeather();
        String dayDescription = weather.getDay().getWeatherDescription();
        String nightDescription = weather.getNight().getWeatherDescription();
        System.out.println(weather); // 👈 tu wypisujesz w konsoli
        System.out.println(dayDescription);
        System.out.println(nightDescription);
        return weather;
    }
    @GetMapping("/weather/forecast")
    public List<WeatherDataDto> getWeatherForecast() throws IOException{
        return weatherService.fetchWeatherForFiveDays();
    }
}


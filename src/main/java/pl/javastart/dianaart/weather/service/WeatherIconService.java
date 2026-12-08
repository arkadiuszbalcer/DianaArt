package pl.javastart.dianaart.weather.service;

import org.springframework.stereotype.Service;
import pl.javastart.dianaart.weather.weather.dto.WeatherDataDto;

@Service
public class WeatherIconService {
    private static final String ICON_PATH = "img/weather/";

    public String getIconPath(String icon, boolean isday){
        String suffix = isday? "_day.png" : "_night.png";
        return ICON_PATH + icon + suffix;
    }
    public void addIconPaths(WeatherDataDto data) {
        if (data.getDay() != null) {
            String dayIconCode = data.getDay().getIcon();
            String dayIconPath = getIconPath(dayIconCode, true);
            data.getDay().setIconPath(dayIconPath);  // nadpisujemy kod ścieżką do ikony
        }
        if (data.getNight() != null) {
            String nightIconCode = String.valueOf(data.getNight().getIcon());
            String nightIconPath = getIconPath(nightIconCode, false);
            data.getNight().setIconPath(nightIconPath);  // nadpisujemy kod ścieżką do ikony
        }
    }
}

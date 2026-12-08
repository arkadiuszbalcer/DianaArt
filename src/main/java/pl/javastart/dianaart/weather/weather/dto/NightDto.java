package pl.javastart.dianaart.weather.weather.dto;

import pl.javastart.dianaart.weather.enu.WeatherIconCode;

import java.util.Optional;

public class NightDto {
             int icon;
             String iconPath;
             int temp_max;
             int temp_min;
             int temp_felt_max;
             int temp_felt_min;
             double precipitation;
             int wind_velocity;
             double precipitation_snow;
             String wind_direction;
             Integer wind_direction_degree;




    public String getWeatherDescription(){
            Optional<WeatherIconCode> iconCode = WeatherIconCode.fromApi(icon);
            return iconCode.map(WeatherIconCode::getDescription).orElse("Nieznany kod ikony");
        }

    public String getIconPath() {
        return iconPath;
    }

    public void setIconPath(String iconPath) {
        this.iconPath = iconPath;
    }

    public int getIcon() {
        return icon;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public int getTemp_max() {
        return temp_max;
    }

    public void setTemp_max(int temp_max) {
        this.temp_max = temp_max;
    }

    public int getTemp_min() {
        return temp_min;
    }

    public void setTemp_min(int temp_min) {
        this.temp_min = temp_min;
    }

    public int getTemp_felt_max() {
        return temp_felt_max;
    }

    public void setTemp_felt_max(int temp_felt_max) {
        this.temp_felt_max = temp_felt_max;
    }

    public int getTemp_felt_min() {
        return temp_felt_min;
    }

    public void setTemp_felt_min(int temp_felt_min) {
        this.temp_felt_min = temp_felt_min;
    }

    public double getPrecipitation() {
        return precipitation;
    }

    public void setPrecipitation(double precipitation) {
        this.precipitation = precipitation;
    }

    public int getWind_velocity() {
        return wind_velocity;
    }

    public void setWind_velocity(int wind_velocity) {
        this.wind_velocity = wind_velocity;
    }

    public double getPrecipitation_snow() {
        return precipitation_snow;
    }

    public void setPrecipitation_snow(double precipitation_snow) {
        this.precipitation_snow = precipitation_snow;
    }

    public String getWind_direction() {
        return wind_direction;
    }

    public void setWind_direction(String wind_direction) {
        this.wind_direction = wind_direction;
    }

    public Integer getWind_direction_degree() {
        return wind_direction_degree;
    }

    public void setWind_direction_degree(Integer wind_direction_degree) {
        this.wind_direction_degree = wind_direction_degree;
    }
}

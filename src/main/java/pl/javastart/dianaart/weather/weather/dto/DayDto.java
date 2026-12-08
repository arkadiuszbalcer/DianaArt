package pl.javastart.dianaart.weather.weather.dto;

import pl.javastart.dianaart.weather.enu.WeatherIconCode;

import java.util.Optional;

public class DayDto {
    private String icon;
    String iconPath;
    private int temp_max;
    private int temp_min;
    private int temp_felt_max;
    private int temp_felt_min;
    private String precipitation;
    private String precipitation_snow;
    private int wind_velocity;
    private String wind_direction;
    private Integer wind_direction_degree; // może być null
    private Integer humidity;              // tylko w day
    private Integer pressure;              // tylko w day
    private Integer uv;                    // tylko w day
    private Integer dew_point;

    public String getWeatherDescription(){
        try {
            int iconCodeInt = Integer.parseInt(icon);
            Optional<WeatherIconCode> iconCode = WeatherIconCode.fromApi(iconCodeInt);
            return iconCode.map(WeatherIconCode::getDescription).orElse("Nieznany kod ikony");
        }catch (NumberFormatException e){
            return "niepoprawny kod ikony";
        }
    }
    public String getIcon() {
        return icon;
    }

    public String getIconPath() {
        return iconPath;
    }

    public void setIconPath(String iconPath) {
        this.iconPath = iconPath;
    }

    public void setIcon(String icon) {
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

    public String getPrecipitation() {
        return precipitation;
    }

    public void setPrecipitation(String precipitation) {
        this.precipitation = precipitation;
    }

    public String getPrecipitation_snow() {
        return precipitation_snow;
    }

    public void setPrecipitation_snow(String precipitation_snow) {
        this.precipitation_snow = precipitation_snow;
    }

    public int getWind_velocity() {
        return wind_velocity;
    }

    public void setWind_velocity(int wind_velocity) {
        this.wind_velocity = wind_velocity;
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

    public Integer getHumidity() {
        return humidity;
    }

    public void setHumidity(Integer humidity) {
        this.humidity = humidity;
    }

    public Integer getPressure() {
        return pressure;
    }

    public void setPressure(Integer pressure) {
        this.pressure = pressure;
    }

    public Integer getUv() {
        return uv;
    }

    public void setUv(Integer uv) {
        this.uv = uv;
    }

    public Integer getDew_point() {
        return dew_point;
    }

    public void setDew_point(Integer dew_point) {
        this.dew_point = dew_point;
    }
}

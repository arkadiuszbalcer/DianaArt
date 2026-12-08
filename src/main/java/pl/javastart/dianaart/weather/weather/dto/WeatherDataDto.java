package pl.javastart.dianaart.weather.weather.dto;

import pl.javastart.dianaart.weather.weather.dto.DayDto;
import pl.javastart.dianaart.weather.weather.dto.NightDto;

public class WeatherDataDto {
    private String date;
    private String sunrise;
    private String sunset;
    private DayDto day;
    private NightDto night;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getSunrise() {
        return sunrise;
    }

    public void setSunrise(String sunrise) {
        this.sunrise = sunrise;
    }

    public String getSunset() {
        return sunset;
    }

    public void setSunset(String sunset) {
        this.sunset = sunset;
    }

    public DayDto getDay() {
        return day;
    }

    public void setDay(DayDto day) {
        this.day = day;
    }

    public NightDto getNight() {
        return night;
    }

    public void setNight(NightDto night) {
        this.night = night;
    }
}

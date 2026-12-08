package pl.javastart.dianaart.weather.enu;

import java.util.Optional;

public enum WeatherIconCode {
        SUNNY(0, "Przeważnie bezchmurnie"),
        PARTLY_CLOUDY(1, "Pogodnie z niewielkim zachmurzeniem"),
        PARTLY_CLOUDY_SNOW_SHOWERS(111, "Pogodnie z niewielkim zachmurzeniem z możliwymi przelotnymi opadami śniegu"),
        PARTLY_CLOUDY_SNOW(112, "Pogodnie z niewielkim zachmurzeniem z możliwymi opadami śniegu"),
        PARTLY_CLOUDY_SLEET_SHOWERS(121, "Pogodnie z niewielkim zachmurzeniem z możliwymi przelotnymi opadami deszczu ze śniegiem"),
        PARTLY_CLOUDY_SLEET(122, "Pogodnie z niewielkim zachmurzeniem z możliwymi opadami deszczu ze śniegiem"),
        PARTLY_CLOUDY_RAIN_SHOWERS(131, "Pogodnie z niewielkim zachmurzeniem z możliwymi przelotnymi opadami deszczu"),
        PARTLY_CLOUDY_RAIN(132, "Pogodnie z niewielkim zachmurzeniem z możliwymi opadami deszczu"),

        MODERATE_CLOUDS(2, "Zachmurzenie umiarkowane"),
        MODERATE_CLOUDS_SNOW_SHOWERS(211, "Zachmurzenie umiarkowane z możliwymi przelotnymi opadami śniegu"),
        MODERATE_CLOUDS_SNOW(212, "Zachmurzenie umiarkowane z możliwymi opadami śniegu"),
        MODERATE_CLOUDS_SLEET_SHOWERS(221, "Zachmurzenie umiarkowane z możliwymi przelotnymi opadami deszczu ze śniegiem"),
        MODERATE_CLOUDS_SLEET(222, "Zachmurzenie umiarkowane z możliwymi opadami deszczu ze śniegiem"),
        MODERATE_CLOUDS_RAIN_SHOWERS(231, "Zachmurzenie umiarkowane z możliwymi przelotnymi opadami deszczu"),
        MODERATE_CLOUDS_RAIN(232, "Zachmurzenie umiarkowane z możliwymi opadami deszczu"),

        LARGE_CLOUDS(3, "Zachmurzenie duże"),
        LARGE_CLOUDS_SNOW_SHOWERS(311, "Zachmurzenie duże z możliwymi przelotnymi opadami śniegu"),
        LARGE_CLOUDS_SNOW(312, "Zachmurzenie duże z możliwymi opadami śniegu"),
        LARGE_CLOUDS_SLEET_SHOWERS(321, "Zachmurzenie duże z możliwymi przelotnymi opadami deszczu ze śniegiem"),
        LARGE_CLOUDS_SLEET(322, "Zachmurzenie duże z możliwymi opadami deszczu ze śniegiem"),
        LARGE_CLOUDS_RAIN_SHOWERS(331, "Zachmurzenie duże z możliwymi przelotnymi opadami deszczu"),
        LARGE_CLOUDS_RAIN(332, "Zachmurzenie duże z możliwymi opadami deszczu"),

        TOTAL_CLOUDS(4, "Zachmurzenie całkowite"),
        TOTAL_CLOUDS_SNOW_SHOWERS(411, "Zachmurzenie całkowite z możliwymi przelotnymi opadami śniegu"),
        TOTAL_CLOUDS_SNOW(412, "Zachmurzenie całkowite z możliwymi opadami śniegu"),
        TOTAL_CLOUDS_SLEET_SHOWERS(421, "Zachmurzenie całkowite z możliwymi przelotnymi opadami deszczu ze śniegiem"),
        TOTAL_CLOUDS_SLEET(422, "Zachmurzenie całkowite z możliwymi opadami deszczu ze śniegiem"),
        TOTAL_CLOUDS_RAIN_SHOWERS(431, "Zachmurzenie całkowite z możliwymi przelotnymi opadami deszczu"),
        TOTAL_CLOUDS_RAIN(432, "Zachmurzenie całkowite z możliwymi opadami deszczu"),

        CIRRUS_CLOUDS(5, "Przeważnie pogodnie z niewielkim zachmurzeniem pierzastym");

        private final int iconCode;
        private final String description;

        WeatherIconCode(int iconCode, String description) {
            this.iconCode = iconCode;
            this.description = description;
        }

        public static Optional<WeatherIconCode> fromApi(int icon){
                for (WeatherIconCode iconNumber: values()){
                        if(iconNumber.iconCode == icon){
                                return Optional.of(iconNumber);
                        }
                }
                return Optional.empty();
        }

        public int getIconCode() {
            return iconCode;
        }

        public String getDescription() {
            return description;
        }
    }
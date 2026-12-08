package pl.javastart.dianaart.warsawinfo.attractions.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AttractionDto(
        @JsonProperty("id") int id,
        @JsonProperty("name") String name,
        @JsonProperty("street") String street,
        @JsonProperty("city") String city,
        @JsonProperty("status") String status,
        @JsonProperty("tickets") String tickets,
        @JsonProperty("hours") String hours,
        @JsonProperty("amenities") AmenitiesDto amenitiesDto,
        @JsonProperty("description") String description,
        @JsonProperty("photo") PhotoDto photoDto,
        @JsonProperty("www") String www,
        @JsonProperty("category") String category,
        @JsonProperty("latlng") LatLngDto latLngDto

) {
}

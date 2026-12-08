package pl.javastart.dianaart.warsawinfo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import pl.javastart.dianaart.warsawinfo.attractions.dto.AttractionDto;
import pl.javastart.dianaart.warsawinfo.attractions.dto.AttractionsResponse;


import java.io.IOException;
import java.util.List;
import java.util.stream.IntStream;

@Service
public class AttractionService {
    private static final String API_URL = "https://api.um.warszawa.pl/api/action/tourism_attraction_get/?apikey=b963f59b-fd7b-4620-8849-88d55999ccaf";
    private final RestTemplate restTemplate;


    public AttractionService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<AttractionDto> fetchAttractions() throws IOException {
        // Deserializujemy całą odpowiedź, czyli obiekt z polem "result" - lista atrakcji
        ResponseEntity<AttractionsResponse> responseEntity = restTemplate.getForEntity(API_URL, AttractionsResponse.class);
        AttractionsResponse body = responseEntity.getBody();
        if (body == null) {
            return List.of();
        }
        return body.result();
    }

    public Page<AttractionDto> fetchPageAttraction(int page, int size) throws IOException {
        List<AttractionDto> all = fetchAttractions();
        int start = page * size;
        int end = Math.min(start + size, all.size());
        if (start >= all.size()) {
            return new PageImpl<>(List.of(), PageRequest.of(page, size), all.size());
        }
        List<AttractionDto> sublist = all.subList(start, end);
        return new PageImpl<>(sublist, PageRequest.of(page, size), all.size());
    }


    public List<String> fetchCategories() throws IOException {
        return fetchAttractions().stream()
                .map(AttractionDto::category)
                .filter(c -> c != null && !c.isBlank())
                .distinct()
                .sorted()
                .toList();

    }
    public Page<AttractionDto> fetchPageAttractionByCategory(String category, int page, int size) throws IOException {
        List<AttractionDto> filtered = fetchAttractions().stream()
                .filter(a -> a.category() != null && a.category().equalsIgnoreCase(category))
                .toList();

        int start = page * size;
        int end = Math.min(start + size, filtered.size());

        if (start >= filtered.size()) {
            return new PageImpl<>(List.of(), PageRequest.of(page, size), filtered.size());
        }

        List<AttractionDto> sublist = filtered.subList(start, end);
        return new PageImpl<>(sublist, PageRequest.of(page, size), filtered.size());
    }

}

package pl.javastart.dianaart;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pl.javastart.dianaart.warsawinfo.attractions.dto.AttractionDto;
import pl.javastart.dianaart.warsawinfo.service.AttractionService;


import java.io.IOException;
import java.util.List;

@Controller
public class AttractionController {
    private final AttractionService attractionService;
    public AttractionController(AttractionService attractionService){
        this.attractionService = attractionService;
    }
    @GetMapping("/attractions")
    public String showAttractions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String category,
            Model model) throws IOException {

    Page<AttractionDto> attractionsPage = attractionService.fetchPageAttraction(page,size);
    List<String> categories = attractionService.fetchCategories();


        model.addAttribute("attractions", attractionsPage);
        model.addAttribute("categories", categories);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", attractionsPage.getTotalPages());


        return "attractions";
    }

    @GetMapping("/api/categories")
    @ResponseBody
    public List<String> getCategories() throws IOException {
        return attractionService.fetchCategories();
    }
    @GetMapping("/api/attractions")
    @ResponseBody
    public Page<AttractionDto> getAttractionsByCategory(
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "6") int size) throws IOException {
        if (category != null && !category.isBlank()) {
            return attractionService.fetchPageAttractionByCategory(category, page, size);
        }
        return attractionService.fetchPageAttraction(page, size);
    }

}

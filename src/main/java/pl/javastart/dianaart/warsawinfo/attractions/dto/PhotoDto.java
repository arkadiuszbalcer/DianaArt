package pl.javastart.dianaart.warsawinfo.attractions.dto;

public record PhotoDto(
        String alt,
        String desc,
        String copyright,
        String thumb,
        String author,
        String url
) {
}

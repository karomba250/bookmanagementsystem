package rw.web.bookmanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookResponse {
    private Long id;
    private String title;
    private String isbn;
    private int publicationYear;
    private int quantity;
    private Long authorId;
    private String authorName;
    private Long categoryId;
    private String categoryName;
}

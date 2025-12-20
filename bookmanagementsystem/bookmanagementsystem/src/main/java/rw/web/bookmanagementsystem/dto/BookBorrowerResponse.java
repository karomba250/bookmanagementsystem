package rw.web.bookmanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookBorrowerResponse {
    private Long id;
    private Long bookId;
    private String bookTitle;
    private Long personId;
    private String personName;
    private LocalDate borrowDate;
    private String status;
}

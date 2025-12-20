package rw.web.bookmanagementsystem.dto;

import lombok.Data;

@Data
public class CreateUserRequest {
    private String email;
    private String password;
    private String fullName;
    /**
     * Optional role string: either "ADMIN", "LIBRARIAN", "USER" or with prefix like "ROLE_ADMIN".
     */
    private String role;
}
package rw.web.bookmanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import rw.web.bookmanagementsystem.module.Role;

@Data
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String email;
    private String fullName;
    private Role role;
}

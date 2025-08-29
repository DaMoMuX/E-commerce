package com.ecommerce.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdaterDTO {
    private String firstName;
    private String lastName;
    private String username;
    private String phoneNumber;
    private String profileImage;
}

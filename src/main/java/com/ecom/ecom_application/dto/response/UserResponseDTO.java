package com.ecom.ecom_application.dto.response;

import com.ecom.ecom_application.dto.request.AddressDTO;
import com.ecom.ecom_application.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Role role;
    private AddressDTO addressDTO;
}

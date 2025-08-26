package com.demo.model;

import lombok.Data;

@Data
public class PersonRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String voterCardNumber;
    private String constituencyId;
}

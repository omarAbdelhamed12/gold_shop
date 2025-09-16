package com.spring.boot.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CustomerDto {
    private Long id;
    private String name;
    private String phone;
    private String address;

}

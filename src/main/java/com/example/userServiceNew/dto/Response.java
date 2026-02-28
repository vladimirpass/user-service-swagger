package com.example.userServiceNew.dto;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Response  extends RepresentationModel<Response> {
    private Integer status;
    private String message;
    private List<String> error;
}
package com.satya.microservices.models;  // same structure in both projects

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Message implements Serializable {
    private String to;
    private String subject;
    private String message;
}

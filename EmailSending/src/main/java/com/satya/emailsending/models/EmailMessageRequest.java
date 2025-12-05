package com.satya.emailsending.models;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailMessageRequest {
    private String to;
    private String subject;
    private String body;
}
package com.satya.emailsending.models;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class EmailResponse {

	private String to;
	private String subject;
	private String body;
	private String from;

}

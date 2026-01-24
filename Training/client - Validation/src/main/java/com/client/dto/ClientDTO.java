package com.client.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;

public class ClientDTO {
//	@Pattern(regexp = "^[A-Z][a-z]{1,16}$", message = "client first name must have atleast 2 characters")
//	@NotEmpty(message = "client first name must  not be empty")
//	@NotNull(message = "client first name must  not be null")
	private String clientFirstName;

	//@Pattern(regexp = "^[A-Z][a-z]{1,16}$", message = "client last name must have atleast 2 characters")
//	@NotEmpty
	private String clientLastName;

//	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@gmail\\.com$", message = "Please enter valid email")
//	@NotEmpty(message = "email name must  not be empty")
//	@Email
	private String email;


//	@Pattern(regexp = "^[0-9]+$")
//	@NotEmpty(message = "phone must  not be empty")
//	@Size(min = 10, max = 12, message = "client phone must have 10 to 12 characters")
	private String phone;

	public ClientDTO() {
		super();
	}

	public ClientDTO(List<String> errors) {
	}

	public String getClientFirstName() {
		return clientFirstName;
	}

	public void setClientFirstName(String clientFirstName) {
		this.clientFirstName = clientFirstName;
	}

	public String getClientLastName() {
		return clientLastName;
	}

	public void setClientLastName(String clientLastName) {
		this.clientLastName = clientLastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
}

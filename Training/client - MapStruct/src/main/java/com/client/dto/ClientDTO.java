package com.client.dto;

import jakarta.persistence.Column;

import java.time.LocalDateTime;

public class ClientDTO {
	private String clientFirstName;

	private String clientLastName;

	private String email;

	private String phone;

	private LocalDateTime creation;

	private LocalDateTime updation;

	public ClientDTO(String clientFirstName, String clientLastName, String email, String phone, LocalDateTime creation, LocalDateTime updation) {
		this.clientFirstName = clientFirstName;
		this.clientLastName = clientLastName;
		this.email = email;
		this.phone = phone;
		this.creation = creation;
		this.updation = updation;
	}

	public ClientDTO() {
		super();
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

	public LocalDateTime getCreation() {
		return creation;
	}

	public void setCreation(LocalDateTime creation) {
		this.creation = creation;
	}

	public LocalDateTime getUpdation() {
		return updation;
	}

	public void setUpdation(LocalDateTime updation) {
		this.updation = updation;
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

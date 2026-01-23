package com.client.dto;

import jakarta.persistence.Column;

import java.time.LocalDateTime;

public class ClientDTO {
	private String clientFirstName;
	@Column
	private String clientLastName;
	@Column
	private String email;
	@Column
	private String phone;
	@Column
	private LocalDateTime creation;
	@Column
	private LocalDateTime updation;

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

package com.rocker.users.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "contacts")
@SuppressWarnings(value = "unused")
public class Contact {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long contactId;

	@NotBlank
	@Column(name = "phone_number", unique = true)
	private String phoneNumber;

//    @Column(name = "alt_email")
//    private String alternatePhone;

	@Column(name = "alt_email", unique = true)
	private String alternateEmail;

	@OneToOne
	@JoinColumn(name = "user_id")
	@JsonBackReference
	private User user;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	public Contact() {
	}

	private Contact(Builder builder) {
		this.contactId = builder.contactId;
		this.phoneNumber = builder.phoneNumber;
//    	this.alternatePhone = builder.alternatePhone;
		this.alternateEmail = builder.alternateEmail;
		this.user = builder.user;
	}

	public static class Builder {
		private Long contactId;
		private String phoneNumber;
		private String alternatePhone;
		private String alternateEmail;
		private User user;

		public Builder setContactId(Long contactId) {
			this.contactId = contactId;
			return this;
		}

		public Builder setPhoneNumber(String phoneNumber) {
			this.phoneNumber = phoneNumber;
			return this;
		}

		public Builder setAlternatePhone(String alternatePhone) {
			this.alternatePhone = alternatePhone;
			return this;
		}

		public Builder setAlternateEmail(String email) {
			this.alternateEmail = email;
			return this;
		}

		public Builder setUser(User user) {
			this.user = user;
			return this;
		}

		public Contact build() {
			return new Contact(this);
		}

	}

	public Long getContactId() {
		return contactId;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

//	public String getAlternatePhone() {
//		return alternatePhone;
//	}

	public String getAlternateEmail() {
		return alternateEmail;
	}

	public User getUser() {
		return user;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	@PrePersist
	public void onCreate() {
		if (createdAt == null) {
			createdAt = LocalDateTime.now();
		}
		if (updatedAt == null) {
			updatedAt = LocalDateTime.now();
		}
	}

	@PreUpdate
	public void onUpdate() {
		updatedAt = LocalDateTime.now();
	}

	public void setUser(User user) {
		this.user = user;
	}

	public static Builder builder() {
	    return new Builder();
	}
}

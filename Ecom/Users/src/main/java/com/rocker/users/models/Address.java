package com.rocker.users.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "addresses")
@SuppressWarnings(value = "unused")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    @NotBlank
    @Column(name = "street")
    private String street;
    
    @NotBlank
    @Column(name = "city")
    private String city;
    
    @NotBlank
    @Column(name = "state")
    private String state;
    
    @NotBlank
    @Column(name = "postal_code")
    private String postalCode;
    
    @NotBlank
    @Column(name = "country")
    private String country;
    
    @Column(name = "is_default")
    private Boolean isDefault;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;
    
    public Address() {} 
    
    private Address(Builder builder) {
    	this.addressId = builder.addressId;
    	this.street = builder.street;
    	this.city = builder.city;
    	this.state = builder.state;
    	this.postalCode = builder.postalCode;
    	this.country = builder.country;
    	this.user = builder.user;
    }
    
    public static class Builder{
    	private Long addressId;
	    private String street;
	    private String city;
	    private String state;
	    private String postalCode;
	    private String country;
	    private User user;
	    public Builder setAddressId(Long addressId) {
			this.addressId = addressId;
			return this;
		}
		public Builder setStreet(String street) {
			this.street = street;
			return this;
		}
		public Builder setCity(String city) {
			this.city = city;
			return this;
		}
		public Builder setState(String state) {
			this.state = state;
			return this;
		}
		public Builder setPostalCode(String postalCode) {
			this.postalCode = postalCode;
			return this;
		}
		public Builder setCountry(String country) {
			this.country = country;
			return this;
		}
		public Builder setUser(User user) {
			this.user = user;
			return this;
		}
		public Address build() {
	    	return new Address(this);
	    }
    }

	public Long getAddressId() {
		return addressId;
	}

	public String getStreet() {
		return street;
	}

	public String getCity() {
		return city;
	}

	public String getState() {
		return state;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public String getCountry() {
		return country;
	}

	public Boolean getIsDefault() {
		return isDefault;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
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
    
    public static Builder builder() {
    	return new Builder();
    }
    
}

package com.rocker.users.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "users")
@SuppressWarnings(value = "unused")
public class User implements UserDetails{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @NotBlank
    @Column(name = "username", unique = true)
    private String username;
    
    @NotBlank
    @Email
    @Column(name = "email", unique = true)
    private String email;
    
    @NotBlank
    @Column(name = "password")
    private String password;
    
    @NotBlank
    @Column(name = "first_name")
    private String firstName;
    
    @NotBlank
    @Column(name = "last_name")
    private String lastName;
    
    @NotBlank
    @Column(name = "role")
    private String role = "CUST";
    
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private Contact contact;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Address> addresses = new ArrayList<>();

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public User() {} 
    
    private User(Builder builder) {
    	this.username = builder.username;
    	this.email = builder.email;
    	this.password = builder.password;
    	this.firstName = builder.firstName;
    	this.lastName = builder.lastName;
    	this.role = builder.role;
    	this.contact = builder.contact;
    	this.addresses = builder.addresses;
    }
    
    public static class Builder{
    	 private Long userId;
         private String username;
         private String email;
         private String password;
         private String firstName;
         private String lastName;
         private String role;
         private Contact contact;
         private List<Address> addresses = new ArrayList<>();
         private LocalDateTime createdAt;
         private LocalDateTime updatedAt;
         
		 public Builder setUserId(Long userId) {
			 this.userId = userId;
			 return this;
		 }
		 public Builder setUsername(String username) {
			 this.username = username;
			 return this;
		 }
		 public Builder setEmail(String email) {
			 this.email = email;
			 return this;
		 }
		 public Builder setPassword(String password) {
			 this.password = password;
			 return this;
		 }
		 public Builder setFirstName(String firstName) {
			 this.firstName = firstName;
			 return this;
		 }
		 public Builder setLastName(String lastName) {
			 this.lastName = lastName;
			 return this;
		 }
		 public Builder setRole(String role) {
			 this.role = role;
			 return this;
		 }
		 public Builder setContact(Contact contact) {
			 this.contact = contact;
			 return this;
		 }
		 public Builder setAddresses(List<Address> addresses) {
			 this.addresses = addresses;
			 return this;
		 }
         
         public User build() {
        	 return new User(this);
         }
    }

		public Long getUserId() {
			return userId;
		}
	
		public String getUsername() {
			return username;
		}
	
		public String getEmail() {
			return email;
		}
	
		public String getPassword() {
			return password;
		}
	
		public String getFirstName() {
			return firstName;
		}
	
		public String getLastName() {
			return lastName;
		}
	
		public String getRole() {
			return role;
		}
	
		public Contact getContact() {
			return contact;
		}
	
		public List<Address> getAddresses() {
			return addresses;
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
	    
	    public static Builder builder() {
	    	return new Builder();
	    }

		public void setContact(Contact contact) {
			this.contact = contact;
		}

		public void setAddresses(List<Address> addresses) {
			this.addresses = addresses;
		}

		@Override
		public Collection<? extends GrantedAuthority> getAuthorities() {
			
			return List.of();
		}

}

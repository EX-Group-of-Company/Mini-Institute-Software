package com.magneq_soft.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@AllArgsConstructor
@RequiredArgsConstructor
@Entity
@Table(name="users")
@Data
public class Users {
	@Id
	@Column(name = "user_id")
	private String userId;
	private String role;
	private String username;
	@Column(name = "phone_number")
	private String phoneNumber;

	private String email;
	private String password;
	private String city;
	private String state;
	private String slipno;

	
}

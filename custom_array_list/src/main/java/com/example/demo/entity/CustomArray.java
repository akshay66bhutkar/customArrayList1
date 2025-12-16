package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="CustomArray")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomArray {
	
	@Id
	private Integer id;
	
	private String firstname;
	
	private String lastname;

}

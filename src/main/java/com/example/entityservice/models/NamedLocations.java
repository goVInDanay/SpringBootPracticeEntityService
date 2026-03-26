package com.example.entityservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NamedLocations extends BaseModel {

	@OneToOne
	private ExactLocation location;

	private String name;
	private String zipCode;
	private String city;
	private String state;
	private String country;
}

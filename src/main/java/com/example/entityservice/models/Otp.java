package com.example.entityservice.models;

import java.util.Random;

import com.fasterxml.jackson.databind.deser.Deserializers.Base;

import jakarta.persistence.Entity;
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
public class Otp extends Base {
	private String code;
	private String sentTo;

	public static Otp make(String phoneNumber) {
		Random random = new Random();

		Integer code = random.nextInt(9000) + 1000;
		return Otp.builder().code(code.toString()).sentTo(phoneNumber).build();
	}
}

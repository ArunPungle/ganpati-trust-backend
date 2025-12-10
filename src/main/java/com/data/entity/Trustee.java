package com.data.entity;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "trustee")
@AllArgsConstructor
@NoArgsConstructor
public class Trustee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonProperty("id")
	private Long id;

	@JsonProperty("name")
	private String name;

	@JsonProperty("position")
	private String position;

	@JsonProperty("img")
	private String img;

	@JsonProperty("designation")
	private String designation;
}

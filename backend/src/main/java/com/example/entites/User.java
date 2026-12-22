package com.example.entites;

import com.example.entites.enums.Role;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "userId"))
public class User extends BaseEntity {
	private String fullName;
	@Column(unique = true)
	private String email;
	@Column(unique = true)
	private String phone;
	private String passwordHash;
	@Enumerated(EnumType.STRING)
	private Role role;
	private boolean isActive;
	@ManyToOne
	@JoinColumn(name = "pump_id", nullable = true)
	private PetrolPump pump;

}
//ftbhbj
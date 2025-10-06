package com.blogging.one.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {
	
	private int id;
	
	@NotEmpty
	@Size(min = 4, message = "Username Must be min of 4 characters")
	private String name;
	
	@Email(message = "email address is not valid!!")
	private String email;
	
	@NotEmpty
	private String about;
	
	@NotEmpty
	@Size(min=3, max=10, message = "Password must be min of 3 chars and max of 10 chars")
	@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).*$", message = "Password must contain atleast one Uppercase, Lowercase and one special character")
	private String password;
}

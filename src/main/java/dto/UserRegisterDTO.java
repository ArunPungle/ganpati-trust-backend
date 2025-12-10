package dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterDTO {
	private String fullname;
	private String email;
	private String password;
}

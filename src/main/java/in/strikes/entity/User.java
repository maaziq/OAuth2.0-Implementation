package in.strikes.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	
	private String email;
	
	private String provider;
	
	private String providerSubject;

	public User(String name, String email, String provider, String providerSubject) {
		super();
		this.name = name;
		this.email = email;
		this.provider = provider;
		this.providerSubject = providerSubject;
	}
	
	

}

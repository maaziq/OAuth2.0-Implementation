package in.strikes.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import in.strikes.entity.User;
import in.strikes.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	
	@GetMapping("/")
	public String home() {
		
		return """
				Public Home
				
				Login Using : localhost:8080/oauth2/authorization/google
				
				""";
	}
	
	
	
	@GetMapping("/profile")
	public Map<String, Object> profile(@AuthenticationPrincipal OidcUser oidcUser) {
		
		User user = userService.findByProviderAndSubject("google", oidcUser.getSubject()).orElseThrow();
		
		Map<String, Object> response = new HashMap<>();
		
		response.put("internalUserId", user.getId());
		
		response.put("provider", user.getProvider());
		
		response.put("subject", oidcUser.getSubject());
		
		response.put("name", oidcUser.getClaimAsString("name"));
		
		response.put("email", oidcUser.getClaimAsString("email"));
		
		return response;
	}
}

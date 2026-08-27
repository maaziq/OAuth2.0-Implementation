package in.strikes.service;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;


@Service
public class CustomOidcUserService implements OAuth2UserService<OidcUserRequest, OidcUser> {
	
	@Autowired
	private UserService userService;
	
	private final OidcUserService oidcUserService = new OidcUserService();

	@Override
	public @Nullable OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {

		OidcUser oidcUser = oidcUserService.loadUser(userRequest);
		
		String provider = userRequest.getClientRegistration().getRegistrationId();
		
		userService.registerOrUpdate(provider, oidcUser);
		
		return oidcUser;
	}

}

package in.strikes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import in.strikes.service.CustomOidcUserService;

@Configuration
public class SecurityConfiguration {
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity, CustomOidcUserService customOidcUserService) {
		
		
		httpSecurity.authorizeHttpRequests(auth -> 
				auth.requestMatchers("/")
				.permitAll()
				.anyRequest()
				.authenticated()
		)
		.oauth2Login( oauth -> 
				oauth.userInfoEndpoint(userInfo -> 
				userInfo.oidcUserService(customOidcUserService)
				)
				.defaultSuccessUrl("/profile", true)
		);
		
		return httpSecurity.build();
	}

}

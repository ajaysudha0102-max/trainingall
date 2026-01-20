package com.ey.services;
 
import java.util.Collections;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.ey.enums.Role;
import com.ey.model.Authority;
import com.ey.model.User;
import com.ey.repository.UserRepository;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {
 
	@Autowired
 
	private UserRepository userRepository;
 
	@Override
 
	public OAuth2User loadUser(OAuth2UserRequest userRequest) {
 
		OAuth2User oAuth2User = super.loadUser(userRequest);
 
		//Get user attributes
 
		String sub= oAuth2User.getAttribute("sub");
 
		String email= oAuth2User.getAttribute("email");
 
		String name= oAuth2User.getAttribute("name");
 
		//Check if user already exists in the DB
 
		Optional<User> existingUser = userRepository.findById(sub);
 
		if(existingUser.isEmpty()) {
 
			// Create a new user
 
			User newUser = new User();
 
			newUser.setUsername(sub);
 
			newUser.setPassword(""); // No pass for OAuth2
 
			newUser.setEnabled("true");
 
			newUser.setProvider("OAUTH2");
 
			newUser.setName(name);
 
			newUser.setEmail(email);
 
			Authority authority = new Authority();
 
			authority.setAuthority(Role.ROLE_USER);
 
			authority.setUser(newUser);
 
			newUser.setAuthorities(Set.of(authority));
 
			userRepository.save(newUser);
 
 
		}
 
		return new DefaultOAuth2User(
 
				Collections.singleton(new SimpleGrantedAuthority("ROLE_USER")),
 
				oAuth2User.getAttributes(),
 
				"sub"
 
				);
 
	}
 

}

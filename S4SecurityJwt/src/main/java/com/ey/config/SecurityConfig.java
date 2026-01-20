package com.ey.config;

import javax.sql.DataSource;

import org.apache.catalina.Session;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ey.security.JwtAuthenticationFilter;
import com.ey.security.JwtAuthorizationFilter;
import com.ey.security.JwtUtil;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	private final JwtUtil jwtUtil;
	public SecurityConfig(JwtUtil jwtUtil) {
		this.jwtUtil=jwtUtil;
	}
	
	@Bean
	public UserDetailsService userDetailsService(DataSource dataSource) {
		JdbcDaoImpl jdbcDao = new JdbcDaoImpl();
		jdbcDao.setDataSource(dataSource);
		jdbcDao.setUsersByUsernameQuery("SELECT username,password,enabled From usersn where username =?");
		jdbcDao.setAuthoritiesByUsernameQuery("select username,authority from authorities where username =?");
		return jdbcDao;
	}
	@Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
	 throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager,
			UserDetailsService 	userDetailsService) throws Exception {
		JwtAuthenticationFilter jwtAuthFil=new JwtAuthenticationFilter(authenticationManager, jwtUtil);
		jwtAuthFil.setFilterProcessesUrl("/login");
		http.csrf(csrf -> csrf.disable())
		.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(requests -> requests
					.requestMatchers("/signup").permitAll()
						.requestMatchers("/admin/**").hasRole("ADMIN")
						.requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")
						.anyRequest().authenticated()
				)
				.formLogin(form -> form.permitAll())
				.addFilter(jwtAuthFil)
				.addFilterBefore(new JwtAuthorizationFilter(jwtUtil,userDetailsService),UsernamePasswordAuthenticationFilter.class )
				.logout(logout -> logout.permitAll());
		return http.build();

	}

}

package com.ey.entity;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
		@Id
		private String username;
		private String password;
		private boolean enabled;
		
		@Column(nullable=false)
		private String provider;
		
		@Column(nullable=true)
		private String name;
		
		@Column(nullable=true)
		private String email;
		
		@OneToMany(mappedBy="user",cascade=CascadeType.ALL,fetch=FetchType.EAGER)
		private Set<Authority> authorities;

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public boolean isEnabled() {
			return enabled;
		}

		public void setEnabled(boolean enabled) {
			this.enabled = enabled;
		}

		public String getProvider() {
			return provider;
		}

		public void setProvider(String provider) {
			this.provider = provider;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public Set<Authority> getAuthorities() {
			return authorities;
		}

		public void setAuthorities(Set<Authority> authorities) {
			this.authorities = authorities;
		}
		
		@Override
		public String toString() {
			return "User [username=" + username + ", password=" + password + ", enabled=" + enabled + ", provider="
					+ provider + ", name=" + name + ", email=" + email + ", authorities=" + authorities.stream().map(a->a.getAuthority()).toList() + "]";
		}	
	 
	public User(String username, String password, boolean enabled, String provider, String name, String email,

				Set<Authority> authorities) {

			super();
			this.username = username;
			this.password = password;
			this.enabled = enabled;
			this.provider = provider;
			this.name = name;
			this.email = email;
			this.authorities = authorities;
		}
		public User() {
			super();
		}
	 
		
}



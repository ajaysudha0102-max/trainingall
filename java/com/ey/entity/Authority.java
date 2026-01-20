package com.ey.entity;



import com.ey.enums.Role;
import com.ey.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="authorities")
public class Authority {
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private Long id;
		
		@Enumerated(EnumType.STRING)
		@Column(nullable=false)
		private Role authority;
		
		
		@ManyToOne
		@JoinColumn(name="username",nullable=false)
		private User user;


		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public Role getAuthority() {
			return authority;
		}


		public void setAuthority(Role authority) {
			this.authority = authority;
		}


		public User getUser() {
			return user;
		}


		public void setUser(User user2) {
			this.user = user2;
		}


		@Override
		public String toString() {
			return "Authority [id=" + id + ", authority=" + authority + ", user=" + user + "]";
		}


		public Authority(Role authority, User user) {
			super();
			this.authority = authority;
			this.user = user;
		}


		public Authority(Long id, Role authority, User user) {
			super();
			this.id = id;
			this.authority = authority;
			this.user = user;
		}


		public Authority() {
			super();
		}
		
		
		
		
}

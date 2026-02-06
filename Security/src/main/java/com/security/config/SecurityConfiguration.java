package com.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
	
	//To overcome drawback we using INMEMORY Authentication means ceditinals are passed throgh programatically.
	
	@Bean
	public UserDetailsManager get() {
		
		UserDetails u1 = User
							.withUsername("saida")
							.password("{noop}saida")
							.build();
		
		UserDetails u2 = User
							.withUsername("786")
							.password("{noop}786")
							.build();
		
		UserDetails u3 = User
							.withUsername("143")
							.password("{noop}143")
							.build();
		
		return new InMemoryUserDetailsManager(u1,u2,u3);
	}
	
	//bydefault security applies all API endpoints but i don't want to that
	//to customizing security we are using HttpSecurityFilterchaine
	
	
	/*🧠 Step-by-Step Explanation
	- @Bean
	This tells Spring to treat this method as a bean definition. It will be used to configure the security filter chain.
	
	- SecurityFilterChain sec(HttpSecurity http)
	This method receives a HttpSecurity object and returns a configured SecurityFilterChain.
	
	- authorizeHttpRequests(...)
	This configures which HTTP requests are allowed without authentication and which require it.
	
	- requestMatchers("/greet").permitAll()
	This line allows anyone (even unauthenticated users) to access the /greet endpoint.
	
	- anyRequest().authenticated()
	All other requests (except /greet) must be authenticated.
	
	- formLogin(Customizer.withDefaults())
	Enables form-based login with default settings. This means users will see a login form when accessing protected resources.
	
	- httpBasic(Customizer.withDefaults())
	Enables HTTP Basic authentication, which is useful for tools like Postman or curl.
	
	- return http.build();
	Finalizes the security configuration and returns the built SecurityFilterChain.
 	*/


	
	@Bean
	public SecurityFilterChain sec(HttpSecurity http) {
		
		http
		.authorizeHttpRequests(r->(r).requestMatchers("/greet").permitAll()
				.anyRequest()
				.authenticated())
				.formLogin(Customizer.withDefaults())
				.httpBasic(Customizer.withDefaults());
		
		return http.build();
				
				
		
	}

}

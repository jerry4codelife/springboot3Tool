package com.jerry.springboot3Tool.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;

//方法層級授權
@EnableMethodSecurity
//設定用的Class
@Configuration
//Spring Security客製化設定
@EnableWebSecurity
public class MySecurityConfig{
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(csrf -> csrf.disable())
				.httpBasic(Customizer.withDefaults())
//				.formLogin(Customizer.withDefaults())
				// 定義哪些Url需不需要驗證
				.authorizeHttpRequests(request -> request
						//url路徑設定 requestMatchers()、anyRequest()
						// 不須驗證即可請求API
//						.requestMatchers("/register").permitAll()
//						.requestMatchers("/line").permitAll()
//						.requestMatchers("/hello").hasRole("ADMIN")
//						.requestMatchers("/welcome").hasAnyRole("ADMIN", "NORMAL_MEMBER")
						//三種控制授權的方法hasRole、hasAuthority、access
						//hasRole會自動加上ROLE_前綴
						//hasAuthority不會自動加上ROLE_前綴，直接抓資料庫的值
						//access組合不同種方法
						//.requestMatchers("/test1").hasRole("ADMIN")
						//.requestMatchers("/test2").hasAnyAuthority("ROLE_ADMIN")
						//.requestMatchers("/test3").access(new WebExpressionAuthorizationManager("hasRole('ADMIN') AND hasIpAddress('192.168.0.1/24')"))
						// 需驗證才能請求API
//						.anyRequest().authenticated())
						.anyRequest().permitAll())
				.build();
	}
	//創建一個Bean，並且放到Spring容器保管
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

//	@Bean
//	public InMemoryUserDetailsManager userDetailsManager() throws Exception {
//		UserDetails userTest1 = User
//				.withUsername("test1")
//				// {}告訴Spring要使用哪種加密方式
//				// noop、bcrypt、pbkdf2、scrypt、sha256
//				.password("{noop}111")
//				.roles("ADMIN", "USER")
//				.build();
//		UserDetails userTest2 = User
//				.withUsername("test2")
//				.password("{noop}222")
//				.roles("USER")
//				.build();
//		return new InMemoryUserDetailsManager(userTest1, userTest2);
//	}



//	@Bean
//    public UserDetailsService customUserDetailsService() {
//        return new MyUserDetailService();
//	}
//	
//	@Bean
//	public DaoAuthenticationProvider provider() throws Exception {
//		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//		provider.setUserDetailsService(userDetailsManager());
//		provider.setUserDetailsService(customUserDetailsService());
//		return provider;
//	}

}

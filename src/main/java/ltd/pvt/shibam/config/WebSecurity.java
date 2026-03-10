package ltd.pvt.shibam.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurity {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
		
//		httpSecurity.authorizeHttpRequests(auth->
//		
//				auth.requestMatchers("/").permitAll().anyRequest().authenticated())
//		 .formLogin(Customizer.withDefaults());
    	
    	httpSecurity.csrf(customizer -> customizer.disable());
    	httpSecurity.authorizeHttpRequests(request -> request.anyRequest().authenticated());
    	httpSecurity.formLogin(Customizer.withDefaults());
		httpSecurity.httpBasic(Customizer.withDefaults());
		return httpSecurity.build();
	}
}

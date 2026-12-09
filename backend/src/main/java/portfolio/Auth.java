package portfolio;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
@Configuration public class Auth {
 @Bean PasswordEncoder encoder(){return new BCryptPasswordEncoder(12);}
 @Bean UserDetailsService users(JdbcTemplate db){return name->db.query("SELECT username,password FROM accounts WHERE username=?", (rs,n)->User.withUsername(rs.getString(1)).password(rs.getString(2)).roles("USER").build(),name).stream().findFirst().orElseThrow(()->new UsernameNotFoundException("Unknown user"));}
 @Bean SecurityFilterChain security(HttpSecurity http)throws Exception{return http.authorizeHttpRequests(a->a.requestMatchers("/api/register","/api/csrf").permitAll().anyRequest().authenticated()).httpBasic(b->{}).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).csrf(c->c.csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())).build();}
}

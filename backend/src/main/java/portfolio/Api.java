package portfolio;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import java.security.Principal;
import java.time.LocalDate;
import java.util.*;
@RestController @RequestMapping("/api") public class Api {
 private final Entries entries;private final JdbcTemplate db;private final PasswordEncoder encoder;
 public Api(Entries e,JdbcTemplate d,PasswordEncoder p){entries=e;db=d;encoder=p;}
 public record Registration(@NotBlank @Pattern(regexp="[A-Za-z0-9_.-]{3,80}") String username,@NotBlank @Size(min=12,max=64) String password){}
 public record Input(@NotBlank @Size(max=120) String company,@NotBlank @Size(max=120) String role,@NotNull Entry.Stage status,LocalDate deadline,LocalDate interview,LocalDate followup,@NotNull @Size(max=1000) String skills,@NotNull @Size(max=120) String resume,boolean fee,@NotNull @Size(max=500) String source){}
 @GetMapping("/csrf") public Map<String,String> csrf(CsrfToken token){return Map.of("token",token.getToken(),"header",token.getHeaderName());}
 @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED) public void register(@Valid @RequestBody Registration r){if(r.password().getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72)throw new ResponseStatusException(HttpStatus.BAD_REQUEST);int n=db.update("INSERT INTO accounts(username,password) VALUES (?,?) ON CONFLICT DO NOTHING",r.username(),encoder.encode(r.password()));if(n==0)throw new ResponseStatusException(HttpStatus.CONFLICT);}
 public record Profile(@NotNull @Size(max=2000) String skills){}
 @GetMapping("/profile") public Profile profile(Principal p){return new Profile(db.queryForObject("SELECT skills FROM accounts WHERE username=?",String.class,p.getName()));}
 @PutMapping("/profile") public Profile profile(Principal p,@Valid @RequestBody Profile profile){db.update("UPDATE accounts SET skills=? WHERE username=?",profile.skills(),p.getName());return profile;}
 @GetMapping("/applications") public List<Entry> list(Principal p){return entries.findByOwnerOrderByIdDesc(p.getName());}
 @PostMapping("/applications") @ResponseStatus(HttpStatus.CREATED) public Entry add(Principal p,@Valid @RequestBody Input i){var e=new Entry();e.owner=p.getName();return save(e,i);}
 @PutMapping("/applications/{id}") public Entry edit(Principal p,@PathVariable Long id,@Valid @RequestBody Input i){return save(find(p,id),i);}
 @DeleteMapping("/applications/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(Principal p,@PathVariable Long id){entries.delete(find(p,id));}
 private Entry find(Principal p,Long id){return entries.findByIdAndOwner(id,p.getName()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 private Entry save(Entry e,Input i){e.company=i.company();e.role=i.role();e.status=i.status();e.deadline=i.deadline();e.interview=i.interview();e.followup=i.followup();e.skills=i.skills();e.resume=i.resume();e.fee=i.fee();e.source=i.source();return entries.save(e);}
}

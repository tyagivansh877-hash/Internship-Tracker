package portfolio;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="applications") public class Entry {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false,length=80) public String owner;
 @Column(nullable=false,length=120) public String company,role,resume;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) public Stage status;
 public LocalDate deadline,interview,followup;
 @Column(nullable=false,length=1000) public String skills;
 @Column(nullable=false,length=500) public String source;
 public boolean fee;
 public enum Stage {SAVED,APPLIED,SHORTLISTED,INTERVIEW,OFFER,REJECTED}
}

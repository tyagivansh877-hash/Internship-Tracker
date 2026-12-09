package portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface Entries extends JpaRepository<Entry,Long>{List<Entry> findByOwnerOrderByIdDesc(String owner);Optional<Entry> findByIdAndOwner(Long id,String owner);}

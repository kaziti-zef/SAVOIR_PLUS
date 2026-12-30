package cm.savoirplus.lecon.repository;

import cm.savoirplus.lecon.entity.Lecon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeconRepository extends JpaRepository<Lecon, Long> {
}

package cm.savoirplus.taxonomie.repository;

import cm.savoirplus.taxonomie.entity.Matiere;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data ecrit les requetes SQL a partir du nom des methodes. */
public interface MatiereRepository extends JpaRepository<Matiere, Long> {

    List<Matiere> findAllByOrderByNomAsc();

    List<Matiere> findBySystemeIdOrderByNomAsc(Long systemeId);

    boolean existsBySystemeIdAndCode(Long systemeId, String code);
}

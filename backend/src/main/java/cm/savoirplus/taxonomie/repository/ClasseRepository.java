package cm.savoirplus.taxonomie.repository;

import cm.savoirplus.taxonomie.entity.Classe;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClasseRepository extends JpaRepository<Classe, Long>{
    @Query("""
            select c from Classe c
            join fetch c.cycle cy
            join fetch cy.educationType t
            join fetch t.system s
            order by s.id, t.id, cy.displayOrder, c.displayOrder, c.name
            """)
    List<Classe> findAllWithSystem();
}

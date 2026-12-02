package backend;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PriljubljenReceptRepository extends JpaRepository<PriljubljenRecept, Long> {
    List<PriljubljenRecept> findByUporabnik_IdOrderByIdDesc(Long uporabnikId);
    Optional<PriljubljenRecept> findByUporabnik_IdAndRecept_Id(Long uporabnikId, Long receptId);
    void deleteByRecept_Id(Long receptId);
    void deleteByUporabnik_Id(Long uporabnikId);
}

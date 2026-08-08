package app.repositories;
import app.entities.PublicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PublicationEntityRepository extends JpaRepository<PublicationEntity, Long> {
    List<PublicationEntity> findByCopiesGreaterThan(int copies);
}

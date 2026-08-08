package app.repositories;
import app.entities.PublicationEntity;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
public class PublicationEntityRepositoryTest {
    @Autowired private PublicationEntityRepository repo;
    @BeforeEach public void clean() { repo.deleteAll(); }
    @Test public void testNicheDerivedQuery() {
        repo.save(new PublicationEntity("T-01", "Spring Guide", 49.99, 10));
        repo.save(new PublicationEntity("T-02", "Legacy Code", 19.99, 2));
        List<PublicationEntity> res = repo.findByCopiesGreaterThan(5);
        assertEquals(1, res.size());
    }
}

package app;
import app.entities.PublicationEntity;
import app.repositories.PublicationEntityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class Application {
    public static void main(String[] args) { SpringApplication.run(Application.class, args); }
    @Bean public CommandLineRunner seeder(PublicationEntityRepository repo) {
        return args -> { if(repo.count() == 0) {
            repo.save(new PublicationEntity("SEEDED-01", "Default Spring Book", 59.99, 20));
            repo.save(new PublicationEntity("SEEDED-02", "Default Thymeleaf Book", 39.99, 15));
        }};
    }
}

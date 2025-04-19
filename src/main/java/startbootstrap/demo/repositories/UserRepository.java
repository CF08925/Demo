package startbootstrap.demo.repositories;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.data.jpa.repository.JpaRepository;
import startbootstrap.demo.models.User;


public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}

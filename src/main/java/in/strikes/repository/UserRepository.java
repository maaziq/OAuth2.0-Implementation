package in.strikes.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import in.strikes.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	
	Optional<User> findByProviderAndProviderSubject(String provider, String providerSubject);

}

package Authentication.AuthFinal_1.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import Authentication.AuthFinal_1.model.User;

import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

    User findByUsername(String username);
}
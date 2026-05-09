package net.javaguides.sms.repository;


import net.javaguides.sms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    ThreadLocal<Object> findByEmail(String email);
}

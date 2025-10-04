package codingon.spring_boot_security.repository;

import codingon.spring_boot_security.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);
    Boolean existsByEmail(String email);
    UserEntity findByEmailAndPassword(String email, String password);
}

// boolean: true, false
// Boolean: true, false, null -> 때문에 레퍼 타입 불리언 쓴 것 (여기선 null 나올 일 없긴 하지만 관례상)
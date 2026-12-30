package se.lexicon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.entity.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
}
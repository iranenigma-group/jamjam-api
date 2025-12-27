package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.UserQuestion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserQuestionRepository extends JpaRepository<UserQuestion, Long> {
    List<UserQuestion> findByUser(User user);
    Optional<UserQuestion> findFirstByUserOrderByTimestampDesc(User user);
    Optional<UserQuestion> findByIdAndUser(Long id, User user);
    Page<UserQuestion> findByQuestion_QuestionContainingIgnoreCaseOrUser_UsernameContainingIgnoreCase(String questionText, String username, Pageable pageable);
}

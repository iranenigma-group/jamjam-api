package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    Page<Question> findByQuestionContainingIgnoreCase(String question, Pageable pageable);
}

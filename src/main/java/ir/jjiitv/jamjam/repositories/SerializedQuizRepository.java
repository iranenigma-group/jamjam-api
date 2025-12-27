package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.SerializedQuiz;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SerializedQuizRepository extends JpaRepository<SerializedQuiz, Long> {
    Page<SerializedQuiz> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}

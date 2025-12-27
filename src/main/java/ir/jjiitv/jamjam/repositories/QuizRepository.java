package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Quiz;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    Page<Quiz> findByCategoryContainingIgnoreCase(String category, Pageable pageable);}

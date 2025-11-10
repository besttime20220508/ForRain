package com.tist.repository;

import com.tist.domain.QuestionsAnswers;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * @author 柯伯昌
 */
@Repository
public interface QuestionsAnswersRepository extends BaseRepository<QuestionsAnswers, String> {

        @Query("SELECT q FROM QuestionsAnswers q " +
                        "WHERE (:department IS NULL OR q.department LIKE %:department%) " +
                        "AND (:question IS NULL OR q.question LIKE %:question%)")
        Page<QuestionsAnswers> queryAll(@Param("department") String department,
                        @Param("question") String question,
                        Pageable pageable);

        Page<QuestionsAnswers> findAll(Map<String, Object> conditions, Pageable pageable);
}

package com.tist.service;

import com.tist.domain.QuestionsAnswers;
import com.tist.repository.QuestionsAnswersRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * @author 柯伯昌
 */
public interface QuestionsAnswersService extends AbstractEntityService<QuestionsAnswers, QuestionsAnswersRepository> {

    QuestionsAnswers fetchAndUpdateBy(QuestionsAnswers source);

    Page<QuestionsAnswers> queryAll(Map<String, String> conditions, Pageable pageable);

    List<QuestionsAnswers> queryAll(Map<String, String> conditions);
}

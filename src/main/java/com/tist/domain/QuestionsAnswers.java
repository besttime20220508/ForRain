package com.tist.domain;

import com.fasterxml.jackson.annotation.JsonView;
import com.tist.annotation.Logable;
import com.tist.bean.json.View;
import com.tist.domain.enum_package.LogableOperation;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

/**
 * @author 柯伯昌
 */
@Entity
@Table(name = "tist_questionsanswers")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class QuestionsAnswers extends AbstractEntity {

    private static final long serialVersionUID = 1L;

    /** 發布單位 */
    @Column(name = "department_", length = 64)
    private String department;

    /** 問題內容 */
    @Column(name = "question_", length = 500)
    private String question;

    /** 回覆內容 */
    @Column(name = "answer_", columnDefinition = "TEXT")
    private String answer;
}

package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * @author Hibiki
 */
@Getter
@RequiredArgsConstructor
public enum QuestionsAnswersType implements Encodable {
    ;

    @NonNull
    private final String code;
}

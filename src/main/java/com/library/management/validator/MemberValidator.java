package com.library.management.validator;

import com.library.management.model.Member;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

/**
 * Extra cross-field validation for {@link Member}.
 */
@Component
public class MemberValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Member.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Member member = (Member) target;

        if (member.getRegistrationDate() != null && member.getRegistrationDate().isAfter(java.time.LocalDate.now())) {
            errors.rejectValue("registrationDate", "invalid", "Registration date cannot be in the future");
        }
    }
}

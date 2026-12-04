package com.niu.middleware.fight.one.server;

import com.niu.middleware.fight.one.model.dto.PraiseDto;
import org.junit.jupiter.api.Test;

import javax.validation.ConstraintViolation;
import javax.validation.ValidatorFactory;
import javax.validation.Validation;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidationCompatibilityTest {
    @Test
    void validatesExistingJavaxAndHibernateConstraints() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Set<ConstraintViolation<PraiseDto>> errors =
                    factory.getValidator().validate(new PraiseDto(null, null, " "));
            Set<String> paths = errors.stream().map(error -> error.getPropertyPath().toString())
                    .collect(Collectors.toSet());
            assertEquals(3, errors.size());
            assertTrue(paths.contains("userId"));
            assertTrue(paths.contains("articleId"));
            assertTrue(paths.contains("title"));
            assertTrue(factory.getValidator().validate(new PraiseDto(1, 2, "Title")).isEmpty());
        }
    }
}

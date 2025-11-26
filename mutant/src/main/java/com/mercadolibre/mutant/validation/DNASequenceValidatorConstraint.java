package com.mercadolibre.mutant.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DNASequenceValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface DNASequenceValidatorConstraint {

    String message() default "Secuencia de ADN no válida. Debe contener solo los caracteres 'A', 'T', 'C', 'G' y tener la forma de una matriz NxN.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
package com.dreamaway.api.exception;

import lombok.Getter;
import org.springframework.validation.BindingResult;

@Getter
public class BindingResultException extends RuntimeException {

    private final BindingResult bindingResult;

    public BindingResultException(BindingResult bindingResult) {
        super("Binding Result Exception");
        this.bindingResult = bindingResult;
    }

}

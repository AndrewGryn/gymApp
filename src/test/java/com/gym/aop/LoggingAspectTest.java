package com.gym.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.Mockito.*;

class LoggingAspectTest {

    private final LoggingAspect aspect = new LoggingAspect();

    @Test
    void logShouldProceedNormally() throws Throwable {
        ProceedingJoinPoint pjp = mock(ProceedingJoinPoint.class);
        Signature signature = mock(Signature.class);

        when(pjp.getSignature()).thenReturn(signature);
        when(signature.toString()).thenReturn("mockMethod()");
        doReturn("result").when(pjp).proceed();

        Object result = aspect.log(pjp);

        assertAll(
                "LoggingAspect normal flow",
                () -> assertThat(result).isEqualTo("result"),
                () -> verify(pjp).proceed(),
                () -> verify(pjp, atLeastOnce()).getSignature()
        );
    }

    @Test
    void logShouldRethrowException() throws Throwable {
        ProceedingJoinPoint pjp = mock(ProceedingJoinPoint.class);
        Signature signature = mock(Signature.class);

        when(pjp.getSignature()).thenReturn(signature);
        when(signature.toString()).thenReturn("mockMethod()");
        doThrow(new RuntimeException("fail")).when(pjp).proceed();

        RuntimeException ex = catchThrowableOfType(() -> aspect.log(pjp), RuntimeException.class);

        assertAll(
                "LoggingAspect exception flow",
                () -> assertThat(ex).hasMessage("fail"),
                () -> verify(pjp).proceed(),
                () -> verify(pjp, atLeastOnce()).getSignature() // змінили тут
        );
    }
}
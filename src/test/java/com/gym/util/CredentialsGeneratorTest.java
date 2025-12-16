package com.gym.util;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertAll;

class CredentialsGeneratorTest {

    private final CredentialsGenerator generator = new CredentialsGenerator();

    @Test
    void generatePasswordShouldHaveCorrectLengthAndChars() {
        String password = generator.generatePassword();

        assertAll(
                "Generated password",
                () -> assertThat(password).hasSize(10),
                () -> assertThat(password).matches("[A-Za-z0-9]{10}")
        );
    }

    @Test
    void generateMultiplePasswordsShouldBeDifferent() {
        String p1 = generator.generatePassword();
        String p2 = generator.generatePassword();

        assertThat(p1).isNotEqualTo(p2);
    }
}


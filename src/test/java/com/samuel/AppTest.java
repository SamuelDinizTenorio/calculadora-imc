package com.samuel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

@DisplayName("App Main Class Tests")
class AppTest {

    @Test
    @DisplayName("Should instantiate App successfully")
    void shouldInstantiateApp() {
        App app = new App();
        assertThat(app).isNotNull();
    }

    @Test
    @DisplayName("Should execute main method and exit cleanly when option 0 is provided")
    void shouldExecuteMainMethodSuccessfully() {
        InputStream originalIn = System.in;
        try {
            ByteArrayInputStream in = new ByteArrayInputStream("0\n".getBytes(StandardCharsets.UTF_8));
            System.setIn(in);

            assertThatCode(() -> App.main(new String[]{})).doesNotThrowAnyException();
        } finally {
            System.setIn(originalIn);
        }
    }
}

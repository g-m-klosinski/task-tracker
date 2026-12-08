package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void appRequiresArgs() {
        assertThrows(
                ArrayIndexOutOfBoundsException.class,
                () -> {
                    App.main(new String[] {});
                });
    }
}

package org.libmansys.ui;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordAuthenticatorTest {

    private final Authenticator auth = new PasswordAuthenticator("secret");

    @Test
    void correctPasswordIsAccepted() {
        assertTrue(auth.authenticate("secret".toCharArray()));
    }

    @Test
    void wrongPasswordIsRejected() {
        assertFalse(auth.authenticate("nope".toCharArray()));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(auth.authenticate(new char[0]));
    }
}
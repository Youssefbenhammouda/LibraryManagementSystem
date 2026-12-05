package org.libmansys.ui;

public class PasswordAuthenticator implements Authenticator {

    private final String expected;

    public PasswordAuthenticator(String expected) {
        this.expected = expected;
    }

    @Override
    public boolean authenticate(char[] password) {
        return String.valueOf(password).equals(expected);
    }
}
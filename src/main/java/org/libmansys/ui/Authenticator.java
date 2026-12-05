package org.libmansys.ui;

public interface Authenticator {
    boolean authenticate(char[] password);
}
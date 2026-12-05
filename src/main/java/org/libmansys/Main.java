package org.libmansys;

import org.libmansys.ui.LibraryMenu;
import org.libmansys.ui.LoginMenu;
import org.libmansys.ui.PasswordAuthenticator;

public class Main {
    public static void main(String[] args) {
        LoginMenu loginMenu = new LoginMenu(new PasswordAuthenticator("root"), () -> new LibraryMenu());
        loginMenu.runLibraryProgram();
    }
}
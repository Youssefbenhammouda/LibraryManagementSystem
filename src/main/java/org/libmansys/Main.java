package org.libmansys;

import org.libmansys.dao.*;
import org.libmansys.service.LibraryService;
import org.libmansys.ui.*;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        DatabaseConfig config = DatabaseConfig.getInstance();
        ConnectionProvider connections = new DatabaseConnector(config);
        LibraryService service = new LibraryService(
                new JdbcBookRepository(connections),
                new JdbcCdRepository(connections),
                new JdbcDvdRepository(connections));
        Dialogs dialogs = new SwingDialogs();
        Authenticator auth = new PasswordAuthenticator("root");

        SwingUtilities.invokeLater(() ->
                new LoginMenu(auth, () -> new LibraryMenu(Menus.build(service, dialogs))).runLibraryProgram());
    }
}
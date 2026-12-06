package org.libmansys.ui.actions;

import org.libmansys.ui.MenuAction;

/** Closes the application. */
public class ExitAction implements MenuAction {

    @Override
    public String label() {
        return "Exit";
    }

    @Override
    public void execute() {
        System.exit(0);
    }
}
package org.libmansys.ui;

import java.util.List;

/** A titled group of actions, shown as one menu of the menu bar. */
public record MenuSection(String title, List<MenuAction> actions) {
}
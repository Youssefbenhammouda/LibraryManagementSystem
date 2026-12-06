package org.libmansys.ui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;

/** Main window, the menu bar is built from the sections it receives. */
public class LibraryMenu extends JFrame {

    public LibraryMenu(List<MenuSection> sections) {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(Color.gray);
        for (MenuSection section : sections) {
            JMenu menu = new JMenu(section.title());
            for (MenuAction action : section.actions()) {
                JMenuItem item = new JMenuItem(action.label());
                item.addActionListener(e -> action.execute());
                menu.add(item);
            }
            menuBar.add(menu);
        }

        JLabel label = new JLabel("Library Management System");
        label.setFont(new Font("Serif", Font.BOLD, 50));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 1000);
        setLayout(new FlowLayout());
        setJMenuBar(menuBar);
        add(label);
        setTitle("Library Management System");
        setVisible(true);
    }
}
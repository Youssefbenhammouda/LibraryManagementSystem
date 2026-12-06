package org.libmansys.ui;

import org.libmansys.model.ItemType;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.*;

public class SwingDialogs implements Dialogs {
    private static final String TITLE = "Library";

    @Override
    public Optional<ItemType> askType() {
        String[] labels = Arrays.stream(ItemType.values()).map(ItemType::label).toArray(String[]::new);
        Object choice = JOptionPane.showInputDialog(null, "Item type:", TITLE,
                JOptionPane.QUESTION_MESSAGE, null, labels, labels[0]);
        return choice == null ? Optional.empty() : ItemType.fromLabel(choice.toString());
    }

    @Override
    public OptionalInt askInt(String prompt) {
        Optional<String> text = askText(prompt);
        if (text.isEmpty()) {
            return OptionalInt.empty();
        }
        try {
            return OptionalInt.of(Integer.parseInt(text.get()));
        } catch (NumberFormatException e) {
            show("Please enter a whole number.");
            return OptionalInt.empty();
        }
    }

    @Override
    public Optional<String> askText(String prompt) {
        String text = JOptionPane.showInputDialog(null, prompt, TITLE, JOptionPane.QUESTION_MESSAGE);
        return Optional.ofNullable(text).map(String::trim).filter(s -> !s.isEmpty());
    }

    @Override
    public Optional<Double> askDouble(String prompt) {
        Optional<String> text = askText(prompt);
        if (text.isEmpty()) {
            return Optional.empty();
        }
        try {
            return Optional.of(Double.parseDouble(text.get().replace(',', '.')));
        } catch (NumberFormatException e) {
            show("Please enter a number.");
            return Optional.empty();
        }
    }

    @Override
    public Optional<Date> askDate(String prompt) {
        Optional<String> text = askText(prompt + " (yyyy-MM-dd)");
        if (text.isEmpty()) {
            return Optional.empty();
        }
        try {
            LocalDate date = LocalDate.parse(text.get());
            return Optional.of(Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        } catch (DateTimeParseException e) {
            show("Please use the format yyyy-MM-dd.");
            return Optional.empty();
        }
    }

    @Override
    public void show(String message) {
        JOptionPane.showMessageDialog(null, message, TITLE, JOptionPane.INFORMATION_MESSAGE);
    }

    /** One dialog with all the lines, scrollable, instead of one popup per item. */
    @Override
    public void showList(String title, List<String> lines) {
        JTextArea area = new JTextArea(String.join("\n", lines), Math.min(lines.size(), 20), 40);
        area.setEditable(false);
        JOptionPane.showMessageDialog(null, new JScrollPane(area), title, JOptionPane.PLAIN_MESSAGE);
    }
}
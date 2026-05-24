package hospitalmangementsystem.patterns.abstractfactory.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Concrete Factory: Console UI Family.
 * Creates ASCII/text components for standard terminal output.
 */
public class ConsoleUIFactory implements UIComponentFactory {
    @Override
    public MenuComponent createMenu(String title) {
        return new ConsoleMenu(title);
    }

    @Override
    public InputComponent createInput(String label, String hint) {
        return new ConsoleInput(label, hint);
    }

    @Override
    public ButtonComponent createButton(String label, String action) {
        return new ConsoleButton(label, action);
    }

    @Override
    public DividerComponent createDivider() {
        return new ConsoleDivider();
    }

    // ===== Console Product Family implementations =====

    private static class ConsoleMenu implements MenuComponent {
        private final String title;
        private final List<String> options = new ArrayList<>();

        public ConsoleMenu(String title) {
            this.title = title;
        }

        @Override
        public void addOption(String key, String description) {
            options.add(key + ") " + description);
        }

        @Override
        public String render() {
            StringBuilder menu = new StringBuilder();
            menu.append("\n=== ").append(title).append(" ===\n");
            for (String option : options) {
                menu.append("  ").append(option).append("\n");
            }
            return menu.toString();
        }

        @Override
        public String captureSelection(Scanner scanner) {
            System.out.print("Choose: ");
            return scanner.nextLine().trim();
        }
    }

    private static class ConsoleInput implements InputComponent {
        private String label;
        private String hint;

        public ConsoleInput(String label, String hint) {
            this.label = label;
            this.hint = hint;
        }

        @Override
        public void setPrompt(String label) {
            this.label = label;
        }

        @Override
        public void setHint(String hint) {
            this.hint = hint;
        }

        @Override
        public String render() {
            return label + (hint != null ? " (" + hint + ")" : "") + ": ";
        }

        @Override
        public String captureInput(Scanner scanner) {
            System.out.print(render());
            return scanner.nextLine().trim();
        }
    }

    private static class ConsoleButton implements ButtonComponent {
        private String label;
        private String action;

        public ConsoleButton(String label, String action) {
            this.label = label;
            this.action = action;
        }

        @Override
        public void setLabel(String label) {
            this.label = label;
        }

        @Override
        public void setAction(String action) {
            this.action = action;
        }

        @Override
        public String render() {
            return "[" + (label != null ? label : "Button") + "]";
        }

        @Override
        public void trigger() {
            System.out.println("Action triggered: " + action);
        }
    }

    private static class ConsoleDivider implements DividerComponent {
        @Override
        public String render() {
            return "----------------------------------------";
        }
    }
}

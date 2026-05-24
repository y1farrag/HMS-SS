package hospitalmangementsystem.patterns.abstractfactory.ui;

/**
 * Abstract Factory for creating families of related UI components.
 * Part of Abstract Factory Pattern Case #2: UIComponentAbstractFactory.
 *
 * Why this pattern is used:
 *   UI presentation requires multiple cooperating components (menu, input,
 *   button, divider) that must share a consistent visual style. Abstract Factory
 *   ensures a Console factory only produces ASCII-compatible components, Web
 *   factory only HTML components, etc. This allows the same application logic to
 *   adapt to different display environments (terminal, browser, screen reader).
 */
public interface UIComponentFactory {
    MenuComponent createMenu(String title);
    InputComponent createInput(String label, String hint);
    ButtonComponent createButton(String label, String action);
    DividerComponent createDivider();
}

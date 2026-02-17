/*
    ============================================================
                ABSTRACT FACTORY PATTERN - NOTES
    ============================================================

    Pattern: Abstract Factory
    Type: Creational Pattern

    Intent:
    Provide an interface for creating families of related objects
    without specifying their concrete classes.

    Key Idea:
    - We don't create individual objects directly.
    - We create a FAMILY of related objects.
    - The client only depends on interfaces.

    Real-World Example:
    Windows UI vs Mac UI
    Each family must remain consistent.
*/

public class AbstractFactory {

    /*
        ============================================================
        1️⃣ ABSTRACT PRODUCTS
        ------------------------------------------------------------
        These define interfaces for product types.

        Important:
        These are NOT families.
        These are product categories.

        Here:
        - Button is one product type
        - Checkbox is another product type
    */
    interface Button {
        void render();
    }

    interface Checkbox {
        void render();
    }

    /*
        ============================================================
        2️⃣ CONCRETE PRODUCTS (Windows Family)
        ------------------------------------------------------------
        These belong to ONE FAMILY: Windows.

        Rule:
        WindowsButton must work with WindowsCheckbox.
        They form a consistent family.
    */
    static class WindowsButton implements Button {
        public void render() {
            System.out.println("Rendering Windows Button");
        }
    }

    static class WindowsCheckbox implements Checkbox {
        public void render() {
            System.out.println("Rendering Windows Checkbox");
        }
    }

    /*
        ============================================================
        3️⃣ CONCRETE PRODUCTS (Mac Family)
        ------------------------------------------------------------
        Another family.

        Notice:
        Same product types (Button, Checkbox)
        But different implementations.
    */
    static class MacButton implements Button {
        public void render() {
            System.out.println("Rendering Mac Button");
        }
    }

    static class MacCheckbox implements Checkbox {
        public void render() {
            System.out.println("Rendering Mac Checkbox");
        }
    }

    /*
        ============================================================
        4️⃣ ABSTRACT FACTORY
        ------------------------------------------------------------
        This defines creation methods for EACH PRODUCT TYPE.

        IMPORTANT:
        This is what makes it "Abstract Factory"
        because it creates MULTIPLE related products.

        If it created only one product,
        it would just be Factory Method.
    */
    interface GUIFactory {
        Button createButton();
        Checkbox createCheckbox();
    }

    /*
        ============================================================
        5️⃣ CONCRETE FACTORIES
        ------------------------------------------------------------
        Each concrete factory produces ONE FAMILY.

        WindowsFactory -> Only Windows products
        MacFactory -> Only Mac products

        This guarantees consistency.
    */
    static class WindowsFactory implements GUIFactory {
        public Button createButton() {
            return new WindowsButton();
        }

        public Checkbox createCheckbox() {
            return new WindowsCheckbox();
        }
    }

    static class MacFactory implements GUIFactory {
        public Button createButton() {
            return new MacButton();
        }

        public Checkbox createCheckbox() {
            return new MacCheckbox();
        }
    }

    /*
        ============================================================
        6️⃣ CLIENT
        ------------------------------------------------------------
        Client depends ONLY on interfaces:
        - GUIFactory
        - Button
        - Checkbox

        Client does NOT know:
        - WindowsButton
        - MacButton
        - Concrete factory details

        This achieves:
        - Dependency Inversion Principle
        - Open/Closed Principle (for adding new families)
    */
    static class Application {

        private final Button button;
        private final Checkbox checkbox;

        // Factory injected from outside
        public Application(GUIFactory factory) {
            this.button = factory.createButton();
            this.checkbox = factory.createCheckbox();
        }

        public void renderUI() {
            button.render();
            checkbox.render();
        }
    }

    /*
        ============================================================
        7️⃣ MAIN METHOD
        ------------------------------------------------------------
        Switching the entire UI family requires
        changing only ONE LINE.

        That is the power of Abstract Factory.
    */
    public static void main(String[] args) {

        // Change this line to switch families
        GUIFactory factory = new WindowsFactory();
        // GUIFactory factory = new MacFactory();

        Application app = new Application(factory);
        app.renderUI();
    }
}

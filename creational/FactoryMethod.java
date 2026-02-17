/*
    ============================================================
                FACTORY METHOD PATTERN - NOTES
    ============================================================

    Pattern: Factory Method
    Type: Creational Pattern

    Intent:
    Define an interface for creating an object,
    but let subclasses decide which class to instantiate.

    IMPORTANT:
    This example creates ONLY ONE product type: Button.
    That is why this is Factory Method,
    NOT Abstract Factory.
*/

public class FactoryMethod {

    /*
        ============================================================
        1️⃣ PRODUCT INTERFACE
        ------------------------------------------------------------
        Defines what all buttons must implement.
        Client depends only on this interface.
    */
    interface Button {
        void render();
    }

    /*
        ============================================================
        2️⃣ CONCRETE PRODUCTS
        ------------------------------------------------------------
        Different implementations of Button.
    */
    static class WindowsButton implements Button {
        public void render() {
            System.out.println("Rendering Windows Button");
        }
    }

    static class MacButton implements Button {
        public void render() {
            System.out.println("Rendering Mac Button");
        }
    }

    /*
        ============================================================
        3️⃣ CREATOR (ABSTRACT CLASS)
        ------------------------------------------------------------
        This class contains:

        - The factory method (abstract)
        - Business logic that uses the product

        NOTE:
        Business logic calls createButton()
        instead of directly using "new".
    */
    static abstract class Dialog {

        // Factory Method
        protected abstract Button createButton();

        /*
            Business logic method.
            This is fixed.
            Subclasses only change object creation.
        */
        public void renderWindow() {
            Button button = createButton();
            button.render();
        }
    }

    /*
        ============================================================
        4️⃣ CONCRETE CREATORS
        ------------------------------------------------------------
        Each subclass decides which Button to create.

        Adding a new type requires adding a new subclass.
        No existing class is modified.

        That preserves Open/Closed Principle.
    */
    static class WindowsDialog extends Dialog {
        protected Button createButton() {
            return new WindowsButton();
        }
    }

    static class MacDialog extends Dialog {
        protected Button createButton() {
            return new MacButton();
        }
    }

    /*
        ============================================================
        5️⃣ CLIENT CODE
        ------------------------------------------------------------
        Client works with Dialog abstraction.

        It does NOT:
        - Use new WindowsButton()
        - Use switch-case
        - Know about concrete products

        It only chooses which Dialog subclass to use.
    */
    public static void main(String[] args) {

        // Choose which creator to use
        Dialog dialog = new WindowsDialog();
        // Dialog dialog = new MacDialog();

        dialog.renderWindow();
    }
}

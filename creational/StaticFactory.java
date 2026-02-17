/*
    ============================================================
        STATIC FACTORY WITH SELF-REGISTRY - NOTES
    ============================================================

    Pattern Type:
    - Not official GoF pattern
    - Enhanced Simple Factory
    - OCP-friendly static factory

    Core Idea:
    - Factory maintains a registry (Map)
    - Products register themselves
    - Factory never uses switch-case
    - Adding new product requires NO modification of factory
*/

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class StaticFactory {

    /*
        ============================================================
        1️⃣ PRODUCT INTERFACE
        ------------------------------------------------------------
        All buttons implement this.
    */
    interface Button {
        void render();
    }

    /*
        ============================================================
        2️⃣ STATIC FACTORY WITH REGISTRY
        ------------------------------------------------------------
        This is the central creation point.

        Key Concepts:
        - Uses Map<String, Supplier<Button>>
        - Supplier is a functional interface that creates objects
        - No switch-case
        - Open for extension
    */
    static class ButtonFactory {

        // Registry storing button creators
        private static final Map<String, Supplier<Button>> registry = new HashMap<>();

        // Registration method
        public static void register(String key, Supplier<Button> supplier) {
            registry.put(key.toLowerCase(), supplier);
        }

        // Factory method
        public static Button create(String key) {
            Supplier<Button> supplier = registry.get(key.toLowerCase());

            if (supplier == null) {
                throw new IllegalArgumentException("Unknown button type: " + key);
            }

            return supplier.get();
        }
    }

    /*
        ============================================================
        3️⃣ CONCRETE PRODUCT: WindowsButton
        ------------------------------------------------------------
        IMPORTANT:
        Static block registers this class automatically
        when the class is loaded.

        This is SELF-REGISTRATION.
    */
    static class WindowsButton implements Button {

        static {
            ButtonFactory.register("windows", WindowsButton::new);
        }

        public void render() {
            System.out.println("Rendering Windows Button");
        }
    }

    /*
        ============================================================
        4️⃣ CONCRETE PRODUCT: MacButton
        ------------------------------------------------------------
        Same pattern.
        Factory does not know about this class directly.
    */
    static class MacButton implements Button {

        static {
            ButtonFactory.register("mac", MacButton::new);
        }

        public void render() {
            System.out.println("Rendering Mac Button");
        }
    }

    /*
        ============================================================
        5️⃣ MAIN METHOD
        ------------------------------------------------------------
        Notice:
        - No switch-case
        - No modification needed in factory
        - Adding new button only requires new class
    */
    public static void main(String[] args) {

        /*
            Important:
            Force class loading so static blocks execute.
            In real frameworks, class loading is automatic.
        */
        new WindowsButton();
        new MacButton();

        Button button1 = ButtonFactory.create("windows");
        Button button2 = ButtonFactory.create("mac");

        button1.render();
        button2.render();
    }
}

/*
    ============================================================
                ADAPTER PATTERN - BUTTON EXAMPLE
    ============================================================

    Pattern: Adapter
    Type: Structural Pattern

    Intent:
    Allow incompatible interfaces to work together.

    Scenario:
    - Our system expects Button with render()
    - Third-party library provides LegacyButton with draw()
    - We cannot modify LegacyButton
    - We create an Adapter
*/

public class AdapterDemo {

    /*
        ============================================================
        1️⃣ TARGET INTERFACE (What our system expects)
        ------------------------------------------------------------
        This is the interface used everywhere in our application.
    */
    interface Button {
        void render();
    }

    /*
        ============================================================
        2️⃣ EXISTING WORKING IMPLEMENTATION
        ------------------------------------------------------------
        This works normally.
    */
    static class WindowsButton implements Button {
        public void render() {
            System.out.println("Rendering Windows Button");
        }
    }

    /*
        ============================================================
        3️⃣ THIRD-PARTY CLASS (Incompatible)
        ------------------------------------------------------------
        We CANNOT modify this class.

        It does not implement Button.
        It has a different method name: draw()
    */
    static class LegacyButton {

        public void draw() {
            System.out.println("Drawing Legacy Button");
        }
    }

    /*
        ============================================================
        4️⃣ ADAPTER
        ------------------------------------------------------------
        This class:
        - Implements the Target interface (Button)
        - Wraps the incompatible class (LegacyButton)
        - Translates method calls

        Adapter = Wrapper + Translator
    */
    static class LegacyButtonAdapter implements Button {

        private final LegacyButton legacyButton;

        public LegacyButtonAdapter(LegacyButton legacyButton) {
            this.legacyButton = legacyButton;
        }

        @Override
        public void render() {
            // Translate render() → draw()
            legacyButton.draw();
        }
    }

    /*
        ============================================================
        5️⃣ CLIENT CODE
        ------------------------------------------------------------
        Client works ONLY with Button interface.

        It does NOT know:
        - LegacyButton exists
        - Adapter exists
    */
    public static void main(String[] args) {

        // Conventional button
        Button windowsButton = new WindowsButton();
        windowsButton.render();

        // Integrating third-party button with Adapter
        LegacyButton legacy = new LegacyButton();
        Button adaptedButton = new LegacyButtonAdapter(legacy);
        adaptedButton.render();
    }
}

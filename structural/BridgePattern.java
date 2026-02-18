/*
    ============================================================
                    BRIDGE PATTERN - BUTTON + THEME
    ============================================================

    Pattern: Bridge
    Type: Structural Pattern

    Intent:
    Separate abstraction from implementation
    so both can vary independently.

    Problem Solved:
    Avoid class explosion when combining variations.
*/

public class BridgeDemo {

    /*
        ============================================================
        1️⃣ IMPLEMENTATION HIERARCHY
        ------------------------------------------------------------
        This is the "bridge" side.
        Defines how something is done.
    */
    interface Theme {
        String getColor();
    }

    static class LightTheme implements Theme {
        public String getColor() {
            return "Light Theme";
        }
    }

    static class DarkTheme implements Theme {
        public String getColor() {
            return "Dark Theme";
        }
    }

    /*
        ============================================================
        2️⃣ ABSTRACTION HIERARCHY
        ------------------------------------------------------------
        This defines what the object is.
        It holds a reference to Theme.

        Notice:
        Composition is used instead of inheritance.
    */
    static abstract class Button {

        protected Theme theme;  // Bridge connection

        protected Button(Theme theme) {
            this.theme = theme;
        }

        public abstract void render();
    }

    static class WindowsButton extends Button {

        public WindowsButton(Theme theme) {
            super(theme);
        }

        public void render() {
            System.out.println("Windows Button with " + theme.getColor());
        }
    }

    static class MacButton extends Button {

        public MacButton(Theme theme) {
            super(theme);
        }

        public void render() {
            System.out.println("Mac Button with " + theme.getColor());
        }
    }

    /*
        ============================================================
        3️⃣ CLIENT
        ------------------------------------------------------------
        Client can mix and match:
        - WindowsButton + DarkTheme
        - MacButton + LightTheme
        etc.

        No class explosion.
    */
    public static void main(String[] args) {

        Theme dark = new DarkTheme();
        Theme light = new LightTheme();

        Button windowsDark = new WindowsButton(dark);
        Button macLight = new MacButton(light);

        windowsDark.render();
        macLight.render();
    }
}

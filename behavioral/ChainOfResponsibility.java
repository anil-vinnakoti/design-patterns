/*
    ============================================================
              CHAIN OF RESPONSIBILITY - BUTTON CLICK
    ============================================================

    Pattern Type: Behavioral

    Intent:
    Pass request along a chain of handlers.
    Each handler decides to handle or pass forward.

    Key Idea:
    Client does NOT know who handles the request.
*/

public class ChainDemo {

    /*
        ============================================================
        1️⃣ Abstract Handler
        ------------------------------------------------------------
        Holds reference to next handler in chain.
    */
    static abstract class Handler {

        protected Handler next;

        public Handler setNext(Handler next) {
            this.next = next;
            return next; // allows chaining while building chain
        }

        public void handle(String request) {
            if (next != null) {
                next.handle(request);
            }
        }
    }

    /*
        ============================================================
        2️⃣ Concrete Handlers
    */

    static class LoggingHandler extends Handler {
        public void handle(String request) {
            System.out.println("Logging request: " + request);
            super.handle(request); // pass to next
        }
    }

    static class AuthenticationHandler extends Handler {
        public void handle(String request) {
            if (request.contains("admin")) {
                System.out.println("Authentication Passed");
                super.handle(request);
            } else {
                System.out.println("Authentication Failed");
            }
        }
    }

    static class ValidationHandler extends Handler {
        public void handle(String request) {
            if (request.length() > 5) {
                System.out.println("Validation Passed");
                super.handle(request);
            } else {
                System.out.println("Validation Failed");
            }
        }
    }

    /*
        ============================================================
        3️⃣ Client
        ------------------------------------------------------------
        Client only talks to first handler.
        Does not know chain structure.
    */
    public static void main(String[] args) {

        Handler logging = new LoggingHandler();
        Handler auth = new AuthenticationHandler();
        Handler validation = new ValidationHandler();

        // Build chain
        logging.setNext(auth).setNext(validation);

        // Client sends request to first handler only
        logging.handle("admin-click-button");
    }
}

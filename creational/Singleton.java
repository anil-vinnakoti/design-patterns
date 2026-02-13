// ===================== Bad Example =======================
class Logger {
    private static Logger instance;

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null)
            instance = new Logger();
        return instance;
    }
}
//Problem:
//  Not thread safe
//  Global state
//  Hard to test

// ===================== Good Example =======================
class Logger{
    private Logger();

    private static class Holder{
        private static final Logger INSTANCE = new Logger();
    }

    public static Logger getInstance(){
        return Holder.INSTANCE;
    }
}
// Lazy
// Thread safe
// No synchronization cost
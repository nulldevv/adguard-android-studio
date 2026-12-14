package ch.qos.logback.core.status;

public class OnErrorConsoleStatusListener extends ch.qos.logback.core.status.OnPrintStreamStatusListenerBase {
    public OnErrorConsoleStatusListener() {
        super();
    }

    public java.io.PrintStream getPrintStream() {
        return System.err;
    }
}

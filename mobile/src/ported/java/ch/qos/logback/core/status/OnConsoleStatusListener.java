package ch.qos.logback.core.status;

public class OnConsoleStatusListener extends ch.qos.logback.core.status.OnPrintStreamStatusListenerBase {
    public OnConsoleStatusListener() {
        super();
    }

    public java.io.PrintStream getPrintStream() {
        return System.out;
    }
}

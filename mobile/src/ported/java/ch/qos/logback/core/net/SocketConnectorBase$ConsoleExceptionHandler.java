package ch.qos.logback.core.net;

class SocketConnectorBase$ConsoleExceptionHandler implements ch.qos.logback.core.net.SocketConnector$ExceptionHandler {
    private SocketConnectorBase$ConsoleExceptionHandler() {}

    public SocketConnectorBase$ConsoleExceptionHandler(ch.qos.logback.core.net.SocketConnectorBase$1 item) {
        this();
    }

    public void connectionFailed(ch.qos.logback.core.net.SocketConnector socketConnector, Exception exception) {
        java.io.PrintStream printStream = System.out;
        printStream.println((Object) exception);
    }
}

package ch.qos.logback.core.net;

class DefaultSocketConnector$ConsoleExceptionHandler implements ch.qos.logback.core.net.SocketConnector$ExceptionHandler {
    private DefaultSocketConnector$ConsoleExceptionHandler() {}

    public DefaultSocketConnector$ConsoleExceptionHandler(ch.qos.logback.core.net.DefaultSocketConnector$1 item) {
        this();
    }

    public void connectionFailed(ch.qos.logback.core.net.SocketConnector socketConnector, Exception exception) {
        java.io.PrintStream printStream = System.out;
        printStream.println((Object) exception);
    }
}

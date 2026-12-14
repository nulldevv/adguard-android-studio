package ch.qos.logback.classic.net.server;

class RemoteAppenderServerListener extends ch.qos.logback.core.net.server.ServerSocketListener {
    public RemoteAppenderServerListener(java.net.ServerSocket serverSocket) {
        super(serverSocket);
    }

    public ch.qos.logback.classic.net.server.RemoteAppenderClient createClientTyped(String text, java.net.Socket socket) {
        ch.qos.logback.classic.net.server.RemoteAppenderStreamClient remoteAppenderStreamClient = new ch.qos.logback.classic.net.server.RemoteAppenderStreamClient(text, socket);
        return remoteAppenderStreamClient;
    }

    public ch.qos.logback.core.net.server.Client createClient(String text, java.net.Socket socket) {
        ch.qos.logback.classic.net.server.RemoteAppenderClient remoteAppenderClient = this.createClientTyped(text, socket);
        return remoteAppenderClient;
    }
}

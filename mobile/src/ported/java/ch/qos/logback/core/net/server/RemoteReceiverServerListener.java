package ch.qos.logback.core.net.server;

class RemoteReceiverServerListener extends ch.qos.logback.core.net.server.ServerSocketListener {
    public RemoteReceiverServerListener(java.net.ServerSocket serverSocket) {
        super(serverSocket);
    }

    public ch.qos.logback.core.net.server.Client createClient(String text, java.net.Socket socket) {
        ch.qos.logback.core.net.server.RemoteReceiverClient remoteReceiverClient = this.createClientTyped(text, socket);
        return remoteReceiverClient;
    }

    public ch.qos.logback.core.net.server.RemoteReceiverClient createClientTyped(String text, java.net.Socket socket) {
        ch.qos.logback.core.net.server.RemoteReceiverStreamClient remoteReceiverStreamClient = new ch.qos.logback.core.net.server.RemoteReceiverStreamClient(text, socket);
        return remoteReceiverStreamClient;
    }
}

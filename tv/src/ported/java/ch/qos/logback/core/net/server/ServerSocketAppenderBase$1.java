package ch.qos.logback.core.net.server;

class ServerSocketAppenderBase$1 implements ch.qos.logback.core.net.server.ClientVisitor {
    final ch.qos.logback.core.net.server.ServerSocketAppenderBase this$0;
    final java.io.Serializable val$serEvent;

    public ServerSocketAppenderBase$1(ch.qos.logback.core.net.server.ServerSocketAppenderBase serverSocketAppenderBase, java.io.Serializable serializable) {
        this.this$0 = serverSocketAppenderBase;
        this.val$serEvent = serializable;
    }

    public void visit(ch.qos.logback.core.net.server.Client client) {
        ch.qos.logback.core.net.server.RemoteReceiverClient remoteReceiverClient = (ch.qos.logback.core.net.server.RemoteReceiverClient) client;
        this.visit(remoteReceiverClient);
    }

    public void visit(ch.qos.logback.core.net.server.RemoteReceiverClient remoteReceiverClient) {
        java.io.Serializable serializable = this.val$serEvent;
        remoteReceiverClient.offer(serializable);
    }
}

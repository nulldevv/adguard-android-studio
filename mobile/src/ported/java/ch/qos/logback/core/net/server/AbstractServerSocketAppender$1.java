package ch.qos.logback.core.net.server;

class AbstractServerSocketAppender$1 implements ch.qos.logback.core.net.server.ClientVisitor {
    final ch.qos.logback.core.net.server.AbstractServerSocketAppender this$0;
    final java.io.Serializable val$serEvent;

    public AbstractServerSocketAppender$1(ch.qos.logback.core.net.server.AbstractServerSocketAppender abstractServerSocketAppender, java.io.Serializable serializable) {
        this.this$0 = abstractServerSocketAppender;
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

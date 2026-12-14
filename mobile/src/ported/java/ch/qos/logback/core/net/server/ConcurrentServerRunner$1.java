package ch.qos.logback.core.net.server;

class ConcurrentServerRunner$1 implements ch.qos.logback.core.net.server.ClientVisitor {
    final ch.qos.logback.core.net.server.ConcurrentServerRunner this$0;

    public ConcurrentServerRunner$1(ch.qos.logback.core.net.server.ConcurrentServerRunner concurrentServerRunner) {
        this.this$0 = concurrentServerRunner;
    }

    public void visit(ch.qos.logback.core.net.server.Client client) {
        client.close();
    }
}

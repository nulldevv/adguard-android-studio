package ch.qos.logback.classic.net.server;

class RemoteAppenderServerRunner extends ch.qos.logback.core.net.server.ConcurrentServerRunner {
    public RemoteAppenderServerRunner(ch.qos.logback.core.net.server.ServerListener serverListener, java.util.concurrent.Executor executor) {
        super(serverListener, executor);
    }

    public boolean configureClient(ch.qos.logback.classic.net.server.RemoteAppenderClient remoteAppenderClient) {
        ch.qos.logback.core.Context context = this.getContext();
        ch.qos.logback.classic.LoggerContext loggerContext = (ch.qos.logback.classic.LoggerContext) context;
        remoteAppenderClient.setLoggerContext(loggerContext);
        return true;
    }

    public boolean configureClient(ch.qos.logback.core.net.server.Client client) {
        ch.qos.logback.classic.net.server.RemoteAppenderClient remoteAppenderClient = (ch.qos.logback.classic.net.server.RemoteAppenderClient) client;
        return this.configureClient(remoteAppenderClient);
    }
}

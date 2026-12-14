package ch.qos.logback.core.recovery;

public class ResilientSyslogOutputStream extends ch.qos.logback.core.recovery.ResilientOutputStreamBase {
    int port;
    String syslogHost;

    public ResilientSyslogOutputStream(String text, int value) {
        super();
        this.syslogHost = text;
        this.port = value;
        ch.qos.logback.core.net.SyslogOutputStream syslogOutputStream = new ch.qos.logback.core.net.SyslogOutputStream(text, value);
        this.os = syslogOutputStream;
        this.presumedClean = true;
    }

    public String getDescription() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("syslog [");
        String text = this.syslogHost;
        stringBuilder.append(text);
        stringBuilder.append(":");
        int value = this.port;
        stringBuilder.append(value);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public java.io.OutputStream openNewOutputStream() {
        String text = this.syslogHost;
        int value = this.port;
        ch.qos.logback.core.net.SyslogOutputStream syslogOutputStream = new ch.qos.logback.core.net.SyslogOutputStream(text, value);
        return syslogOutputStream;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("c.q.l.c.recovery.ResilientSyslogOutputStream@");
        int value = System.identityHashCode((Object) this);
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}

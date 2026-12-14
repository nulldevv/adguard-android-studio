package ch.qos.logback.core;

public class ConsoleAppender extends ch.qos.logback.core.OutputStreamAppender {
    protected ch.qos.logback.core.joran.spi.ConsoleTarget target;

    public ConsoleAppender() {
        super();
        ch.qos.logback.core.joran.spi.ConsoleTarget consoleTarget = ch.qos.logback.core.joran.spi.ConsoleTarget.SystemOut;
        this.target = consoleTarget;
    }

    private void targetWarn(String text) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(text);
        stringBuilder.append("] should be one of ");
        ch.qos.logback.core.joran.spi.ConsoleTarget[] array = ch.qos.logback.core.joran.spi.ConsoleTarget.values();
        String text2 = java.util.Arrays.toString((Object[]) array);
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        ch.qos.logback.core.status.WarnStatus warnStatus = new ch.qos.logback.core.status.WarnStatus(text3, (Object) this);
        ch.qos.logback.core.status.WarnStatus warnStatus2 = new ch.qos.logback.core.status.WarnStatus("Using previously set target, System.out by default.", (Object) this);
        ((ch.qos.logback.core.status.Status) warnStatus).add((ch.qos.logback.core.status.Status) warnStatus2);
        this.addStatus((ch.qos.logback.core.status.Status) warnStatus);
    }

    public String getTarget() {
        ch.qos.logback.core.joran.spi.ConsoleTarget consoleTarget = this.target;
        return consoleTarget.getName();
    }

    public void setTarget(String text) {
        String text2 = text.trim();
        ch.qos.logback.core.joran.spi.ConsoleTarget consoleTarget = ch.qos.logback.core.joran.spi.ConsoleTarget.findByName(text2);
        if (consoleTarget != null) {
            this.target = consoleTarget;
            return;
        }
        this.targetWarn(text);
    }

    public void start() {
        ch.qos.logback.core.joran.spi.ConsoleTarget consoleTarget = this.target;
        java.io.OutputStream outputStream = consoleTarget.getStream();
        this.setOutputStream(outputStream);
        super.start();
    }
}

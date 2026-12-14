package ch.qos.logback.core.spi;

public class ContextAwareImpl implements ch.qos.logback.core.spi.ContextAware {
    protected ch.qos.logback.core.Context context;
    private int noContextWarning;
    final Object origin;

    public ContextAwareImpl(ch.qos.logback.core.Context context, Object object) {
        this.noContextWarning = 0;
        this.context = context;
        this.origin = object;
    }

    public void addError(String text) {
        Object object = this.getOrigin();
        ch.qos.logback.core.status.ErrorStatus errorStatus = new ch.qos.logback.core.status.ErrorStatus(text, object);
        this.addStatus((ch.qos.logback.core.status.Status) errorStatus);
    }

    public void addError(String text, Throwable throwable) {
        Object object = this.getOrigin();
        ch.qos.logback.core.status.ErrorStatus errorStatus = new ch.qos.logback.core.status.ErrorStatus(text, object, throwable);
        this.addStatus((ch.qos.logback.core.status.Status) errorStatus);
    }

    public void addInfo(String text) {
        Object object = this.getOrigin();
        ch.qos.logback.core.status.InfoStatus infoStatus = new ch.qos.logback.core.status.InfoStatus(text, object);
        this.addStatus((ch.qos.logback.core.status.Status) infoStatus);
    }

    public void addInfo(String text, Throwable throwable) {
        Object object = this.getOrigin();
        ch.qos.logback.core.status.InfoStatus infoStatus = new ch.qos.logback.core.status.InfoStatus(text, object, throwable);
        this.addStatus((ch.qos.logback.core.status.Status) infoStatus);
    }

    public void addStatus(ch.qos.logback.core.status.Status status) {
        ch.qos.logback.core.Context context2 = this.context;
        if (context2 != null) {
            ch.qos.logback.core.status.StatusManager statusManager = context2.getStatusManager();
            if (statusManager == null) {
                return;
            }
            statusManager.add(status);
            return;
        }
        int value = this.noContextWarning;
        int value2 = (value + 1);
        this.noContextWarning = value2;
        if (value != 0) {
            return;
        }
        java.io.PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LOGBACK: No context given for ");
        stringBuilder.append((Object) this);
        String text = stringBuilder.toString();
        printStream.println(text);
    }

    public void addWarn(String text) {
        Object object = this.getOrigin();
        ch.qos.logback.core.status.WarnStatus warnStatus = new ch.qos.logback.core.status.WarnStatus(text, object);
        this.addStatus((ch.qos.logback.core.status.Status) warnStatus);
    }

    public void addWarn(String text, Throwable throwable) {
        Object object = this.getOrigin();
        ch.qos.logback.core.status.WarnStatus warnStatus = new ch.qos.logback.core.status.WarnStatus(text, object, throwable);
        this.addStatus((ch.qos.logback.core.status.Status) warnStatus);
    }

    public ch.qos.logback.core.Context getContext() {
        return this.context;
    }

    public Object getOrigin() {
        return this.origin;
    }

    public ch.qos.logback.core.status.StatusManager getStatusManager() {
        ch.qos.logback.core.Context context2 = this.context;
        if (context2 != null) {
            return context2.getStatusManager();
        }
        return null;
    }

    public void setContext(ch.qos.logback.core.Context context) {
        ch.qos.logback.core.Context context2 = this.context;
        if (context2 != null) {
            if (context2 != context) {
                IllegalStateException illegalStateException = new IllegalStateException("Context has been already set");
                throw illegalStateException;
            }
            return;
        }
        this.context = context;
    }
}

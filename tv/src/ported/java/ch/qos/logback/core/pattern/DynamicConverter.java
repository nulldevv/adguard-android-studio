package ch.qos.logback.core.pattern;

public abstract class DynamicConverter extends ch.qos.logback.core.pattern.FormattingConverter implements ch.qos.logback.core.spi.LifeCycle, ch.qos.logback.core.spi.ContextAware {
    ch.qos.logback.core.spi.ContextAwareBase cab;
    private java.util.List optionList;
    protected boolean started;

    public DynamicConverter() {
        super();
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = new ch.qos.logback.core.spi.ContextAwareBase((ch.qos.logback.core.spi.ContextAware) this);
        this.cab = contextAwareBase;
        this.started = false;
    }

    public void addError(String text) {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        contextAwareBase.addError(text);
    }

    public void addError(String text, Throwable throwable) {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        contextAwareBase.addError(text, throwable);
    }

    public void addInfo(String text) {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        contextAwareBase.addInfo(text);
    }

    public void addInfo(String text, Throwable throwable) {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        contextAwareBase.addInfo(text, throwable);
    }

    public void addStatus(ch.qos.logback.core.status.Status status) {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        contextAwareBase.addStatus(status);
    }

    public void addWarn(String text) {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        contextAwareBase.addWarn(text);
    }

    public void addWarn(String text, Throwable throwable) {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        contextAwareBase.addWarn(text, throwable);
    }

    public ch.qos.logback.core.Context getContext() {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        return contextAwareBase.getContext();
    }

    public String getFirstOption() {
        java.util.List list = this.optionList;
        if (list == null) {
            return null;
        }
        int value = list.size();
        if (value != 0) {
            java.util.List list2 = this.optionList;
            Object object = list2.get(0);
            return (String) object;
        }
        return null;
    }

    public java.util.List getOptionList() {
        return this.optionList;
    }

    public boolean isStarted() {
        return this.started;
    }

    public void setContext(ch.qos.logback.core.Context context) {
        ch.qos.logback.core.spi.ContextAwareBase contextAwareBase = this.cab;
        contextAwareBase.setContext(context);
    }

    public void setOptionList(java.util.List list) {
        this.optionList = list;
    }

    public void start() {
        this.started = true;
    }

    public void stop() {
        this.started = false;
    }
}

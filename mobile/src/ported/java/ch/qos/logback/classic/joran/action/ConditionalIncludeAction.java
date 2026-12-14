package ch.qos.logback.classic.joran.action;

public class ConditionalIncludeAction extends ch.qos.logback.core.joran.action.AbstractIncludeAction {
    public ConditionalIncludeAction() {
        super();
    }

    private java.net.URL peekPath(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext) {
        boolean flag = interpretationContext.isEmpty();
        if (flag) {
            return null;
        }
        Object object = interpretationContext.peekObject();
        boolean flag2 = object instanceof ch.qos.logback.classic.joran.action.ConditionalIncludeAction$State;
        if (!flag2) {
            return null;
        }
        ch.qos.logback.classic.joran.action.ConditionalIncludeAction$State state = (ch.qos.logback.classic.joran.action.ConditionalIncludeAction$State) object;
        java.net.URL uRL = state.getUrl();
        if (uRL == null) {
            return null;
        }
        return uRL;
    }

    private java.net.URL pushPath(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, java.net.URL uRL) {
        ch.qos.logback.classic.joran.action.ConditionalIncludeAction$State state = new ch.qos.logback.classic.joran.action.ConditionalIncludeAction$State(this);
        state.setUrl(uRL);
        interpretationContext.pushObject((Object) state);
        return uRL;
    }

    public void begin(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text, org.xml.sax.Attributes attributes) {
        java.net.URL uRL = this.peekPath(interpretationContext);
        if (uRL == null) {
            super.begin(interpretationContext, text, attributes);
            return;
        }
    }

    public void handleError(String text, Exception exception) {
        if (exception == null) {
            this.addInfo(text);
            return;
        }
        boolean flag = exception instanceof java.io.FileNotFoundException;
        if (flag) {
            this.addInfo(text);
            return;
        }
        boolean flag2 = exception instanceof java.net.UnknownHostException;
        if (flag2) {
            this.addInfo(text);
            return;
        }
        this.addWarn(text, (Throwable) exception);
    }

    public void processInclude(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, java.net.URL uRL) {
        this.pushPath(interpretationContext, uRL);
    }
}

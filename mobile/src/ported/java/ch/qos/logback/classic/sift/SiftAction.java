package ch.qos.logback.classic.sift;

public class SiftAction extends ch.qos.logback.core.joran.action.Action implements ch.qos.logback.core.joran.event.InPlayListener {
    java.util.List seList;

    public SiftAction() {
        super();
    }

    public void begin(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text, org.xml.sax.Attributes attributes) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.seList = arrayList;
        interpretationContext.addInPlayListener((ch.qos.logback.core.joran.event.InPlayListener) this);
    }

    public void end(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text) {
        interpretationContext.removeInPlayListener((ch.qos.logback.core.joran.event.InPlayListener) this);
        Object object = interpretationContext.peekObject();
        boolean flag = object instanceof ch.qos.logback.classic.sift.SiftingAppender;
        if (!flag) {
            return;
        }
        ch.qos.logback.classic.sift.SiftingAppender siftingAppender = (ch.qos.logback.classic.sift.SiftingAppender) object;
        java.util.Map map = interpretationContext.getCopyOfPropertyMap();
        java.util.List list = this.seList;
        String text2 = ((ch.qos.logback.core.sift.SiftingAppenderBase) siftingAppender).getDiscriminatorKey();
        ch.qos.logback.classic.sift.AppenderFactoryUsingJoran appenderFactoryUsingJoran = new ch.qos.logback.classic.sift.AppenderFactoryUsingJoran(list, text2, map);
        ((ch.qos.logback.core.sift.SiftingAppenderBase) siftingAppender).setAppenderFactory((ch.qos.logback.core.sift.AppenderFactory) appenderFactoryUsingJoran);
    }

    public java.util.List getSeList() {
        return this.seList;
    }

    public void inPlay(ch.qos.logback.core.joran.event.SaxEvent saxEvent) {
        java.util.List list = this.seList;
        list.add((Object) saxEvent);
    }
}

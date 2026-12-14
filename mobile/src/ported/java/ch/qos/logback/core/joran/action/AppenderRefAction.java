package ch.qos.logback.core.joran.action;

public class AppenderRefAction extends ch.qos.logback.core.joran.action.Action {
    boolean inError;

    public AppenderRefAction() {
        super();
        this.inError = false;
    }

    public void begin(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text, org.xml.sax.Attributes attributes) {
        this.inError = false;
        Object object = interpretationContext.peekObject();
        boolean flag = object instanceof ch.qos.logback.core.spi.AppenderAttachable;
        if (flag) {
            ch.qos.logback.core.spi.AppenderAttachable appenderAttachable = (ch.qos.logback.core.spi.AppenderAttachable) object;
            String text2 = attributes.getValue("ref");
            String text3 = interpretationContext.subst(text2);
            boolean flag2 = ch.qos.logback.core.util.OptionHelper.isEmpty(text3);
            if (!flag2) {
                java.util.Map map = interpretationContext.getObjectMap();
                Object object2 = map.get((Object) "APPENDER_BAG");
                java.util.HashMap hashMap = (java.util.HashMap) object2;
                Object object3 = hashMap.get((Object) text3);
                ch.qos.logback.core.Appender appender = (ch.qos.logback.core.Appender) object3;
                if (appender != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Attaching appender named [");
                    stringBuilder.append(text3);
                    stringBuilder.append("] to ");
                    stringBuilder.append((Object) appenderAttachable);
                    String text4 = stringBuilder.toString();
                    this.addInfo(text4);
                    appenderAttachable.addAppender(appender);
                    return;
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Could not find an appender named [");
                stringBuilder2.append(text3);
                stringBuilder2.append("]. Did you define it below instead of above in the configuration file?");
                String text5 = stringBuilder2.toString();
                this.inError = true;
                this.addError(text5);
                this.addError("See http://logback.qos.ch/codes.html#appender_order for more details.");
                return;
            }
            this.inError = true;
            this.addError("Missing appender ref attribute in <appender-ref> tag.");
            return;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Could not find an AppenderAttachable at the top of execution stack. Near [");
        stringBuilder3.append(text);
        stringBuilder3.append("] line ");
        int value = this.getLineNumber(interpretationContext);
        stringBuilder3.append(value);
        String text6 = stringBuilder3.toString();
        this.inError = true;
        this.addError(text6);
    }

    public void end(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text) {

    }
}

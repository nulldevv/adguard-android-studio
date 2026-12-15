package ch.qos.logback.classic.joran.action;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.joran.spi.InterpretationContext;
import org.xml.sax.Attributes;

public class ContextNameAction extends Action {
    public void begin(InterpretationContext interpretationContext, String text, Attributes attributes) {
    }

    public void body(InterpretationContext interpretationContext, String text) {
        String text2 = interpretationContext.subst(text);
        StringBuilder builder = new StringBuilder();
        builder.append("Setting logger context name as [");
        builder.append(text2);
        builder.append("]");
        this.addInfo(builder.toString());

        try {
            super.context.setName(text2);
        } catch (IllegalStateException illegalStateException) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("Failed to rename context [");
            builder2.append(super.context.getName());
            builder2.append("] as [");
            builder2.append(text2);
            builder2.append("]");
            this.addError(builder2.toString(), illegalStateException);
        }
    }

    public void end(InterpretationContext interpretationContext, String text) {
    }
}

package ch.qos.logback.classic.joran.action;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.joran.spi.InterpretationContext;
import org.xml.sax.Attributes;

@java.lang.Deprecated
public class LevelAction extends Action {
    boolean inError = false;

    public void begin(InterpretationContext interpretationContext, String text, Attributes attributes) {
        Object name = interpretationContext.peekObject();
        if (!(name instanceof Logger)) {
            this.inError = true;
            this.addError("For element <level>, could not find a logger at the top of execution stack.");
        } else {
            Logger logger = (Logger)name;
            name = logger.getName();
            String text2 = interpretationContext.subst(attributes.getValue("value"));
            Level level;
            if (!"INHERITED".equalsIgnoreCase(text2) && !"NULL".equalsIgnoreCase(text2)) {
                level = Level.toLevel(text2, Level.DEBUG);
            } else {
                level = null;
            }

            logger.setLevel(level);
            StringBuilder builder = new StringBuilder();
            builder.append((String)name);
            builder.append(" level set to ");
            builder.append(logger.getLevel());
            this.addInfo(builder.toString());
        }
    }

    public void end(InterpretationContext interpretationContext, String text) {
    }

    public void finish(InterpretationContext interpretationContext) {
    }
}

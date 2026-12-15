package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.ElementSelector;
import ch.qos.logback.core.joran.spi.InterpretationContext;
import ch.qos.logback.core.joran.spi.RuleStore;
import ch.qos.logback.core.util.OptionHelper;
import org.xml.sax.Attributes;

public class NewRuleAction extends Action {
    boolean inError = false;

    public void begin(InterpretationContext interpretationContext, String value, Attributes attributes) {
        this.inError = false;
        value = attributes.getValue("pattern");
        String value2 = attributes.getValue("actionClass");
        String text;
        if (OptionHelper.isEmpty(value)) {
            this.inError = true;
            text = "No 'pattern' attribute in <newRule>";
        } else {
            if (!OptionHelper.isEmpty(value2)) {
                try {
                    StringBuilder builder = new StringBuilder();
                    builder.append("About to add new Joran parsing rule [");
                    builder.append(value);
                    builder.append(",");
                    builder.append(value2);
                    builder.append("].");
                    this.addInfo(builder.toString());
                    RuleStore joranInterpreter = interpretationContext.getJoranInterpreter().getRuleStore();
                    ElementSelector elementSelector = new ElementSelector(value);
                    joranInterpreter.addRule(elementSelector, value2);
                } catch (Exception error) {
                    this.inError = true;
                    StringBuilder builder2 = new StringBuilder();
                    builder2.append("Could not add new Joran parsing rule [");
                    builder2.append(value);
                    builder2.append(",");
                    builder2.append(value2);
                    builder2.append("]");
                    this.addError(builder2.toString());
                }

                return;
            }

            this.inError = true;
            text = "No 'actionClass' attribute in <newRule>";
        }

        this.addError(text);
    }

    public void end(InterpretationContext interpretationContext, String text) {
    }

    public void finish(InterpretationContext interpretationContext) {
    }
}

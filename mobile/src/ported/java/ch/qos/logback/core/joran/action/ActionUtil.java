package ch.qos.logback.core.joran.action;

public class ActionUtil {
    public ActionUtil() {}

    public static void setProperties(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, java.util.Properties properties, ch.qos.logback.core.joran.action.ActionUtil$Scope scope) {
        int[] array = ch.qos.logback.core.joran.action.ActionUtil$1.$SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope;
        int value = ((Enum) scope).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            interpretationContext.addSubstitutionProperties(properties);
            return;
        }
        if (value2 == 2) {
            ch.qos.logback.core.Context context = ((ch.qos.logback.core.spi.ContextAwareBase) interpretationContext).getContext();
            ch.qos.logback.core.util.ContextUtil contextUtil = new ch.qos.logback.core.util.ContextUtil(context);
            contextUtil.addProperties(properties);
            return;
        }
        if (value2 == 3) {
            ch.qos.logback.core.util.OptionHelper.setSystemProperties((ch.qos.logback.core.spi.ContextAware) interpretationContext, properties);
            return;
        }
    }

    public static void setProperty(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text, String text2, ch.qos.logback.core.joran.action.ActionUtil$Scope scope) {
        int[] array = ch.qos.logback.core.joran.action.ActionUtil$1.$SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope;
        int value = ((Enum) scope).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            interpretationContext.addSubstitutionProperty(text, text2);
            return;
        }
        if (value2 == 2) {
            ch.qos.logback.core.Context context = ((ch.qos.logback.core.spi.ContextAwareBase) interpretationContext).getContext();
            context.putProperty(text, text2);
            return;
        }
        if (value2 == 3) {
            ch.qos.logback.core.util.OptionHelper.setSystemProperty((ch.qos.logback.core.spi.ContextAware) interpretationContext, text, text2);
            return;
        }
    }

    public static ch.qos.logback.core.joran.action.ActionUtil$Scope stringToScope(String text) {
        ch.qos.logback.core.joran.action.ActionUtil$Scope scope = ch.qos.logback.core.joran.action.ActionUtil$Scope.SYSTEM;
        String text2 = scope.toString();
        boolean flag = text2.equalsIgnoreCase(text);
        if (!flag) {
            ch.qos.logback.core.joran.action.ActionUtil$Scope scope2 = ch.qos.logback.core.joran.action.ActionUtil$Scope.CONTEXT;
            String text3 = scope2.toString();
            boolean flag2 = text3.equalsIgnoreCase(text);
            if (!flag2) {
                return ch.qos.logback.core.joran.action.ActionUtil$Scope.LOCAL;
            }
            return scope2;
        }
        return scope;
    }
}

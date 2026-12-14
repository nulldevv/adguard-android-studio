package lowered.com.fasterxml.jackson.databind.jsontype;

/** com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$5 */
public final class BasicPolymorphicTypeValidator$Builder$5 {
    /** Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder; */
    public Object this$0;
    /** Ljava/util/regex/Pattern; */
    public Object val$patternForSubType;

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder;Ljava/util/regex/Pattern;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$5) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$5) self).val$patternForSubType = arg2;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher) self).$init();
        return;
    }

    /** match(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/String;)Z */
    public static int match(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$5) self).val$patternForSubType;
        arg1 = ((api.java.util.regex.Pattern) arg1).matcher(arg2);
        iA1 = ((api.java.util.regex.Matcher) arg1).matches();
        return iA1;
    }
}

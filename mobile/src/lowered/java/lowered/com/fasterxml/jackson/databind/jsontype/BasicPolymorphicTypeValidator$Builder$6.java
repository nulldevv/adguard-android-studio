package lowered.com.fasterxml.jackson.databind.jsontype;

/** com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$6 */
public final class BasicPolymorphicTypeValidator$Builder$6 {
    /** Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder; */
    public Object this$0;
    public String val$prefixForSubType;

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$6) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$6) self).val$prefixForSubType = arg2;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher) self).$init();
        return;
    }

    /** match(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/String;)Z */
    public static int match(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$6) self).val$prefixForSubType;
        iA1 = ((api.java.lang.String) arg2).startsWith(arg1);
        return iA1;
    }
}

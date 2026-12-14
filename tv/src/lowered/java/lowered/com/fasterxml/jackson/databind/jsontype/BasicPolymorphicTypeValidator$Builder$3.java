package lowered.com.fasterxml.jackson.databind.jsontype;

/** com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$3 */
public final class BasicPolymorphicTypeValidator$Builder$3 {
    /** Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder; */
    public Object this$0;
    public String val$prefixForBase;

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$3) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$3) self).val$prefixForBase = arg2;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) self).$init();
        return;
    }

    /** match(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Z */
    public static int match(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.java.lang.Class) arg2).getName();
        arg2 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$3) self).val$prefixForBase;
        iA1 = ((api.java.lang.String) arg1).startsWith(arg2);
        return iA1;
    }
}

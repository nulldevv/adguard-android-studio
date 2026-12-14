package lowered.com.fasterxml.jackson.databind.jsontype;

/** com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$7 */
public final class BasicPolymorphicTypeValidator$Builder$7 {
    /** Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder; */
    public Object this$0;

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$7) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) self).$init();
        return;
    }

    /** match(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Z */
    public static int match(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.lang.Class) arg2).isArray();
        return iA1;
    }
}

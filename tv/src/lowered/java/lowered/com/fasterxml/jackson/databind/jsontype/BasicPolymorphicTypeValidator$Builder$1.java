package lowered.com.fasterxml.jackson.databind.jsontype;

/** com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$1 */
public final class BasicPolymorphicTypeValidator$Builder$1 {
    /** Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder; */
    public Object this$0;
    /** Ljava/lang/Class; */
    public Object val$baseOfBase;

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/BasicPolymorphicTypeValidator$Builder;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$1) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$1) self).val$baseOfBase = arg2;
        ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) self).$init();
        return;
    }

    /** match(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Z */
    public static int match(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$1) self).val$baseOfBase;
        iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
        return iA1;
    }
}

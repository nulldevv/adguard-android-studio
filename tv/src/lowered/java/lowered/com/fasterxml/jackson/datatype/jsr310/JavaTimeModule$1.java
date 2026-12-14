package lowered.com.fasterxml.jackson.datatype.jsr310;

/** com.fasterxml.jackson.datatype.jsr310.JavaTimeModule$1 */
public final class JavaTimeModule$1 {
    /** Lcom/fasterxml/jackson/datatype/jsr310/JavaTimeModule; */
    public Object this$0;

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/JavaTimeModule;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.JavaTimeModule$1) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.databind.deser.ValueInstantiators$Base) self).$init();
        return;
    }

    /** findValueInstantiator(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;)Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object findValueInstantiator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    o1 = api.java.time.ZoneId.class;
                    i2 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i2 == 0) { block = 8; continue; }
                case 1:
                    i2 = (arg3 instanceof api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = arg3;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator.class);
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    block = 5; continue;
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).constructType(o1);
                    arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolve(arg1, arg2, arg1);
                case 5:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o2).canCreateFromString();
                    if (iA2 != 0) { block = 8; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.JavaTimeModule$1) self).this$0;
                    o0 = api.java.lang.String.class;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                    o1 = "of";
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.JavaTimeModule) arg2)._findFactory(arg1, o1, o0);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o2).configureFromStringCreator(arg1);
                case 8:
                    return arg3;
            }
        }
    }
}

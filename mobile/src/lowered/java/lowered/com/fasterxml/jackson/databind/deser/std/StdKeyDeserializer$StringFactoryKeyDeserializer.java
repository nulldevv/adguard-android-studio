package lowered.com.fasterxml.jackson.databind.deser.std;

/** StdKeyDeserializer.java (com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringFactoryKeyDeserializer) */
public final class StdKeyDeserializer$StringFactoryKeyDeserializer {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/reflect/Method; */
    public Object _factoryMethod;

    /** <init>(Ljava/lang/reflect/Method;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.java.lang.reflect.Method) arg1).getDeclaringClass();
        i1 = -1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self).$init(i1, o0);
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringFactoryKeyDeserializer) self)._factoryMethod = arg1;
        return;
    }

    /** _parse(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _parse(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringFactoryKeyDeserializer) self)._factoryMethod;
        i0 = 0;
        o0 = null;
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = ((api.java.lang.reflect.Method) arg2).invoke(o0, arg1);
        return arg1;
    }
}

package lowered.com.fasterxml.jackson.databind.deser.std;

/** StdKeyDeserializer.java (com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringCtorKeyDeserializer) */
public final class StdKeyDeserializer$StringCtorKeyDeserializer {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/reflect/Constructor; */
    public Object _ctor;

    /** <init>(Ljava/lang/reflect/Constructor;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.java.lang.reflect.Constructor) arg1).getDeclaringClass();
        i1 = -1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self).$init(i1, o0);
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringCtorKeyDeserializer) self)._ctor = arg1;
        return;
    }

    /** _parse(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _parse(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringCtorKeyDeserializer) self)._ctor;
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = ((api.java.lang.reflect.Constructor) arg2).newInstance(arg1);
        return arg1;
    }
}

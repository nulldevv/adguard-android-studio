package lowered.com.fasterxml.jackson.databind.deser.std;

/** StdKeyDeserializer.java (com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD) */
public final class StdKeyDeserializer$StringKD {
    /** Lcom/fasterxml/jackson/databind/deser/std/StdKeyDeserializer$StringKD; */
    public static Object sObject;
    /** Lcom/fasterxml/jackson/databind/deser/std/StdKeyDeserializer$StringKD; */
    public static Object sString;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD.$allocate();
        o1 = api.java.lang.String.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD) o0).$init(o1);
        api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD.sString = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD.$allocate();
        o1 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD) o0).$init(o1);
        api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD.sObject = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self).$init(i0, arg1);
        return;
    }

    /** forType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/deser/std/StdKeyDeserializer$StringKD; */
    public static Object forType(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.class;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD.sString;
                    return arg1;
                case 2:
                    o0 = api.java.lang.Object.class;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD.sObject;
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** deserializeKey(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeKey(Object self, Object arg1, Object arg2) throws Throwable {
        return arg1;
    }
}

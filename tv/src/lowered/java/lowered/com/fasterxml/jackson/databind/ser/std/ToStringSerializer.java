package lowered.com.fasterxml.jackson.databind.ser.std;

/** ToStringSerializer.java (com.fasterxml.jackson.databind.ser.std.ToStringSerializer) */
public final class ToStringSerializer {
    /** Lcom/fasterxml/jackson/databind/ser/std/ToStringSerializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase) self).$init(arg1);
        return;
    }

    /** valueToString(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object valueToString(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$toString();
        return arg1;
    }
}

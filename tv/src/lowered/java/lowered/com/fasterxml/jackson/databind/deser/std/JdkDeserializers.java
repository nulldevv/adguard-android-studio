package lowered.com.fasterxml.jackson.databind.deser.std;

/** com.fasterxml.jackson.databind.deser.std.JdkDeserializers */
public final class JdkDeserializers {
    /** Ljava/util/HashSet; */
    public static Object _classNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    api.com.fasterxml.jackson.databind.deser.std.JdkDeserializers._classNames = o0;
                    o6 = api.java.nio.ByteBuffer.class;
                    o7 = api.java.lang.Void.class;
                    o1 = api.java.util.UUID.class;
                    o2 = api.java.util.concurrent.atomic.AtomicBoolean.class;
                    o3 = api.java.util.concurrent.atomic.AtomicInteger.class;
                    o4 = api.java.util.concurrent.atomic.AtomicLong.class;
                    o5 = api.java.lang.StackTraceElement.class;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7};
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 7;
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = api.com.fasterxml.jackson.databind.deser.std.JdkDeserializers._classNames;
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.util.HashSet) o4).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer.types();
                    i2 = java.lang.reflect.Array.getLength(o0);
                case 4:
                    if (i1 >= i2) { block = 6; continue; }
                case 5:
                    o3 = ((Object[]) o0)[i1];
                    o4 = api.com.fasterxml.jackson.databind.deser.std.JdkDeserializers._classNames;
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.util.HashSet) o4).add(o3);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** find(Ljava/lang/Class;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object find(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.JdkDeserializers._classNames;
                    iA1 = ((api.java.util.HashSet) o0).contains(arg2);
                    if (iA1 == 0) { block = 17; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer.findDeserializer(arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    arg2 = api.java.util.UUID.class;
                    if (arg1 != arg2) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) arg1).$init();
                    return arg1;
                case 5:
                    arg2 = api.java.lang.StackTraceElement.class;
                    if (arg1 != arg2) { block = 7; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StackTraceElementDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StackTraceElementDeserializer) arg1).$init();
                    return arg1;
                case 7:
                    arg2 = api.java.util.concurrent.atomic.AtomicBoolean.class;
                    if (arg1 != arg2) { block = 9; continue; }
                case 8:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.AtomicBooleanDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.AtomicBooleanDeserializer) arg1).$init();
                    return arg1;
                case 9:
                    arg2 = api.java.util.concurrent.atomic.AtomicInteger.class;
                    if (arg1 != arg2) { block = 11; continue; }
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.AtomicIntegerDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.AtomicIntegerDeserializer) arg1).$init();
                    return arg1;
                case 11:
                    arg2 = api.java.util.concurrent.atomic.AtomicLong.class;
                    if (arg1 != arg2) { block = 13; continue; }
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.AtomicLongDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.AtomicLongDeserializer) arg1).$init();
                    return arg1;
                case 13:
                    arg2 = api.java.nio.ByteBuffer.class;
                    if (arg1 != arg2) { block = 15; continue; }
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.ByteBufferDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.ByteBufferDeserializer) arg1).$init();
                    return arg1;
                case 15:
                    arg2 = api.java.lang.Void.class;
                    if (arg1 != arg2) { block = 17; continue; }
                case 16:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer.instance;
                    return arg1;
                case 17:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** hasDeserializerFor(Ljava/lang/Class;)Z */
    public static int hasDeserializerFor(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.JdkDeserializers._classNames;
        arg1 = ((api.java.lang.Class) arg1).getName();
        iA0 = ((api.java.util.HashSet) o0).contains(arg1);
        return iA0;
    }
}

package lowered.com.fasterxml.jackson.databind.ser.std;

/** DateSerializer.java (com.fasterxml.jackson.databind.ser.std.DateSerializer) */
public final class DateSerializer {
    /** Lcom/fasterxml/jackson/databind/ser/std/DateSerializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.DateSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.DateSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.DateSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.DateSerializer) self).$init(o0, o0);
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/text/DateFormat;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Date.class;
        ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self).$init(o0, arg1, arg2);
        return;
    }

    /** _timestamp(Ljava/lang/Object;)J */
    public static long _timestamp(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
        l0 = ((api.com.fasterxml.jackson.databind.ser.std.DateSerializer) self)._timestamp(arg1);
        return l0;
    }

    /** _timestamp(Ljava/util/Date;)J */
    public static long _timestamp$2(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    block = 3; continue;
                case 2:
                    l0 = ((api.java.util.Date) arg1).getTime();
                case 3:
                    return l0;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
        ((api.com.fasterxml.jackson.databind.ser.std.DateSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/util/Date;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._asTimestamp(arg3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.com.fasterxml.jackson.databind.ser.std.DateSerializer) self)._timestamp(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(l0);
                    return;
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._serializeAsString(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** withFormat(Ljava/lang/Boolean;Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/ser/std/DateSerializer; */
    public static Object withFormat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.DateSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.DateSerializer) o0).$init(arg1, arg2);
        return o0;
    }

    /** withFormat(Ljava/lang/Boolean;Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/ser/std/DateTimeSerializerBase; */
    public static Object withFormat$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.DateSerializer) self).withFormat(arg1, arg2);
        return arg1;
    }
}

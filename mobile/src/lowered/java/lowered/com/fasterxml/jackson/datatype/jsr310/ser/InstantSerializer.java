package lowered.com.fasterxml.jackson.datatype.jsr310.ser;

/** com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer */
public final class InstantSerializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/ser/InstantSerializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        o2 = api.com.fasterxml.jackson.datatype.jsr310.ser.a.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.a) o2).$init();
        o3 = api.com.fasterxml.jackson.datatype.jsr310.ser.b.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.b) o3).$init();
        o4 = api.com.fasterxml.jackson.datatype.jsr310.ser.c.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.c) o4).$init();
        i5 = 0;
        o5 = null;
        o1 = api.java.time.Instant.class;
        o0 = self;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/InstantSerializer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/InstantSerializer;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** withFeatures(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFeatures(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer.$allocate();
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp;
        o1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer) arg1).$init(self, o0, arg2, o1);
        return arg1;
    }

    /** withFormat(Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFormat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer) arg3).$init(self, arg1, arg2);
        return arg3;
    }
}

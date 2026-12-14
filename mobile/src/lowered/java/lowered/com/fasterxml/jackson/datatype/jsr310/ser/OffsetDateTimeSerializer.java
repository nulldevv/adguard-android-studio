package lowered.com.fasterxml.jackson.datatype.jsr310.ser;

/** com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer */
public final class OffsetDateTimeSerializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/ser/OffsetDateTimeSerializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o2 = api.com.fasterxml.jackson.datatype.jsr310.ser.d.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.d) o2).$init();
        o3 = api.com.fasterxml.jackson.datatype.jsr310.ser.e.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.e) o3).$init();
        o4 = api.com.fasterxml.jackson.datatype.jsr310.ser.f.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.f) o4).$init();
        o5 = api.java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        o1 = api.java.time.OffsetDateTime.class;
        o0 = self;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/OffsetDateTimeSerializer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/OffsetDateTimeSerializer;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** a(Ljava/time/OffsetDateTime;)J */
    public static long a(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer.lambda$new$0(arg1);
        return l0;
    }

    /** lambda$new$0(Ljava/time/OffsetDateTime;)J */
    public static long lambda$new$0(Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = ((api.java.time.OffsetDateTime) arg1).toInstant();
        l0 = ((api.java.time.Instant) arg1).toEpochMilli();
        return l0;
    }

    /** withFeatures(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFeatures(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer.$allocate();
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp;
        o1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer) arg1).$init(self, o0, arg2, o1);
        return arg1;
    }

    /** withFormat(Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFormat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer) arg3).$init(self, arg1, arg2);
        return arg3;
    }
}

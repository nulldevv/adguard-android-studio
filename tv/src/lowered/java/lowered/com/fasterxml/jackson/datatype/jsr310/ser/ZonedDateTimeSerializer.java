package lowered.com.fasterxml.jackson.datatype.jsr310.ser;

/** ZonedDateTimeSerializer.java (com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) */
public final class ZonedDateTimeSerializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/ser/ZonedDateTimeSerializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Boolean; */
    public Object _writeZoneId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/ZonedDateTimeSerializer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).$init(arg1, arg2, arg3, arg4);
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self)._writeZoneId = arg5;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/ZonedDateTimeSerializer;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int iA1 = 0;
        o2 = api.com.fasterxml.jackson.datatype.jsr310.ser.g.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.g) o2).$init();
        o3 = api.com.fasterxml.jackson.datatype.jsr310.ser.h.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.h) o3).$init();
        o4 = api.com.fasterxml.jackson.datatype.jsr310.ser.i.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.i) o4).$init();
        o1 = api.java.time.ZonedDateTime.class;
        o0 = self;
        o5 = arg1;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) o0).$init(o1, o2, o3, o4, o5);
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self)._writeZoneId = arg1;
        return;
    }

    /** a(Ljava/time/ZonedDateTime;)J */
    public static long a(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer.lambda$new$0(arg1);
        return l0;
    }

    /** lambda$new$0(Ljava/time/ZonedDateTime;)J */
    public static long lambda$new$0(Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = ((api.java.time.chrono.ChronoZonedDateTime) arg1).toInstant();
        l0 = ((api.java.time.Instant) arg1).toEpochMilli();
        return l0;
    }

    /** serializationShape(Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object serializationShape(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useTimestamp(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self).shouldWriteWithZoneId(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).$parent$serializationShape(arg1);
                    return arg1;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.time.ZonedDateTime.class);
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/time/ZonedDateTime;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useTimestamp(arg3);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self).shouldWriteWithZoneId(arg3);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg3 = api.java.time.format.DateTimeFormatter.ISO_ZONED_DATE_TIME;
                    arg1 = ((api.java.time.format.DateTimeFormatter) arg3).format(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
                    return;
                case 3:
                    ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).$parent$serialize(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** serialize(Ljava/time/temporal/Temporal;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.time.ZonedDateTime.class);
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** shouldWriteWithZoneId(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int shouldWriteWithZoneId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self)._writeZoneId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_WITH_ZONE_ID;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(o0);
                case 3:
                    return iA1;
            }
        }
    }

    /** withFeatures(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp;
        o2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) o0).$init(self, o1, o2, arg1);
        return o0;
    }

    /** withFeatures(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFeatures$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer.$allocate();
        o2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp;
        o4 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
        o0 = o6;
        o1 = self;
        o3 = arg2;
        o5 = arg1;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** withFormat(Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFormat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        arg3 = api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer.$allocate();
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) self)._writeZoneId;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer) arg3).$init(self, arg1, arg2, o0);
        return arg3;
    }
}
